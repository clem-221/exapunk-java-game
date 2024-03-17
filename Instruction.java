package exapunks;

import java.util.ArrayList;


public class Instruction {
    private String action;
    private String[] arguments;

    public Instruction(String action, String[] arguments) {
        this.action = action;
        this.arguments = arguments;
    }
	
    public static void executeInstruction(Robot robot, Instruction instru, Map map, boolean oneEditorIsEmpty) {
        if (robot.getStatus()){
			switch (instru.action) {
				case "COPY":
        			executerCopy(robot, instru);
        			break;
        		case "ADDI":
        			executerAdd(robot, instru);
        			break;
        		case "MULI":
        			executerMultiply(robot, instru);
        			break;
        		case "SUBI":
        			executerSubstract(robot, instru);
        			break;
        		case "JUMP":
        			executerJump(robot, instru);
        			break;
        		case "FJMP":
        			executerFJump(robot, instru);
        			break;
        		case "LINK":
        			executerLink(robot, instru, map, oneEditorIsEmpty);
        			break;
				case "TJUMP":
					executerTJump(robot, instru);
					break;
        		default: System.out.println("Erreur : Action non reconnue : " + instru.action);
       		}
		}
    }
    
    //Methodes pour les actions 
    private static void executerCopy(Robot robot, Instruction instru){
		int l = instru.arguments.length;
		if (l != 2){
			System.out.println("COPY: wrong arguments number");
		}
		else{
			if (isNumeric(instru.arguments[1])){
				switch (instru.arguments[0]){
					case ("P"):
						robot.setP(Integer.valueOf(instru.arguments[1]));
						break;
					
					case ("p"):
						robot.setP(Integer.valueOf(instru.arguments[1]));
						break;
					
					case ("T"):
						robot.setT(Integer.valueOf(instru.arguments[1]));
						break;
					
					case ("t"):
						robot.setT(Integer.valueOf(instru.arguments[1]));
						break;
					
					default:
						System.out.println("COPY: wrong label name");
						
						break;
				}
			}
			else{
				System.out.println("COPY: wrong argument type");
				
			}
		}
    } 
    private static void executerAdd(Robot robot, Instruction instru){
		int l = instru.arguments.length;
		if (l != 3 || l!= 1){
			System.out.println("COPY: wrong arguments number");
        }
		else{
			if(l==3){
				if (isNumeric(instru.arguments[1])){
					/*additionne le label de l'argument 1 avec la valeur de l'argument 2 
					et on stocke le resultat dans le label de l'argument 3*/
					switch (instru.arguments[0]){
						case ("P"):
							if(instru.arguments[2] == "P" || instru.arguments[2] == "p"){
								robot.setP(robot.getP() + 	Integer.valueOf(instru.arguments[1]));
								break;
							}
							if(instru.arguments[2] == "T" || instru.arguments[2] == "t"){
								robot.setT(robot.getP() + 	Integer.valueOf(instru.arguments[1]));
								break;
							}
							System.out.println("COPY: wrong label name");
							
							break;
						
						case ("p"):
							if(instru.arguments[2] == "P" || instru.arguments[2] == "p"){
								robot.setP(robot.getP() + 	Integer.valueOf(instru.arguments[1]));
								break;
							}
							if(instru.arguments[2] == "T" || instru.arguments[2] == "t"){
								robot.setT(robot.getP() + 	Integer.valueOf(instru.arguments[1]));
								break;
							}
							System.out.println("COPY: wrong label name");
						
							break;
						
						case ("T"):
							if(instru.arguments[2] == "P" || instru.arguments[2] == "p"){
								robot.setP(robot.getT() + 	Integer.valueOf(instru.arguments[1]));
								break;
							}
							if(instru.arguments[2] == "T" || instru.arguments[2] == "t"){
								robot.setT(robot.getT() + 	Integer.valueOf(instru.arguments[1]));
								break;
							}
							System.out.println("COPY: wrong label name");
							
							break;
							
						case ("t"):
							if(instru.arguments[2] == "P" || instru.arguments[2] == "p"){
								robot.setP(robot.getT() + 	Integer.valueOf(instru.arguments[1]));
								break;
							}
							if(instru.arguments[2] == "T" || instru.arguments[2] == "t"){
								robot.setT(robot.getT() + 	Integer.valueOf(instru.arguments[1]));
								break;
							}
							System.out.println("COPY: wrong label name");
							
							break;
						
						default:
							System.out.println("COPY: wrong label name");
							
							break;
					}
				}else{
					System.out.println("COPY: wrong argument type");
					
				}
			}
			if (l==1){
				//un seul argument addition sur p pa default
				if (isNumeric(instru.arguments[0])){
					robot.setP(robot.getP() + 	Integer.valueOf(instru.arguments[1]));
				}
				else{
					System.out.println("COPY: wrong argument type");
					
				}
			}	
		}
	}
    private static void executerMultiply(Robot robot, Instruction instru){
		int l = instru.arguments.length;
		if (l != 3 || l!= 1){
			System.out.println("COPY: wrong arguments number");
			
        }
		else{
			if(l==3){
				if (isNumeric(instru.arguments[1])){
					/*multiplie le label de l'argument 1 avec la valeur de l'argument 2 
					et on stocke le resultat dans le label de l'argument 3*/
					switch (instru.arguments[0]){
						case ("P"):
							if(instru.arguments[2] == "P" || instru.arguments[2] == "p"){
								robot.setP(robot.getP() * 	Integer.valueOf(instru.arguments[1]));
								break;
							}
							if(instru.arguments[2] == "T" || instru.arguments[2] == "t"){
								robot.setT(robot.getP() * 	Integer.valueOf(instru.arguments[1]));
								break;
							}
							System.out.println("COPY: wrong label name");
							
							break;
						
						case ("p"):
							if(instru.arguments[2] == "P" || instru.arguments[2] == "p"){
								robot.setP(robot.getP() * 	Integer.valueOf(instru.arguments[1]));
								break;
							}
							if(instru.arguments[2] == "T" || instru.arguments[2] == "t"){
								robot.setT(robot.getP() * 	Integer.valueOf(instru.arguments[1]));
								break;
							}
							System.out.println("COPY: wrong label name");
						
							break;
						
						case ("T"):
							if(instru.arguments[2] == "P" || instru.arguments[2] == "p"){
								robot.setP(robot.getT() * 	Integer.valueOf(instru.arguments[1]));
								break;
							}
							if(instru.arguments[2] == "T" || instru.arguments[2] == "t"){
								robot.setT(robot.getT() * 	Integer.valueOf(instru.arguments[1]));
								break;
							}
							System.out.println("COPY: wrong label name");
						
							break;
							
						case ("t"):
							if(instru.arguments[2] == "P" || instru.arguments[2] == "p"){
								robot.setP(robot.getT() * 	Integer.valueOf(instru.arguments[1]));
								break;
							}
							if(instru.arguments[2] == "T" || instru.arguments[2] == "t"){
								robot.setT(robot.getT() * 	Integer.valueOf(instru.arguments[1]));
								break;
							}
							System.out.println("COPY: wrong label name");
						
							break;
						
						default:
							System.out.println("COPY: wrong label name");
						
							break;
					}
				}else{
					System.out.println("COPY: wrong argument type");
				
				}
			}
			if (l==1){
				//un seul argument addition sur p pa default
				if (isNumeric(instru.arguments[0])){
					robot.setP(robot.getP() * 	Integer.valueOf(instru.arguments[1]));
				}
				else{
					System.out.println("COPY: wrong argument type");
				}
			}	
		}
    }
    private static void executerSubstract(Robot robot, Instruction instru){
		int l = instru.arguments.length;
		if (l != 3 || l!= 1){
			System.out.println("COPY: wrong arguments number");
		
        }
		else{
			if(l==3){
				if (isNumeric(instru.arguments[1])){
					/*soustrait le label de l'argument 1 avec la valeur de l'argument 2 
					et on stocke le resultat dans le label de l'argument 3*/
					switch (instru.arguments[0]){
						case ("P"):
							if(instru.arguments[2] == "P" || instru.arguments[2] == "p"){
								robot.setP(robot.getP() - 	Integer.valueOf(instru.arguments[1]));
								break;
							}
							if(instru.arguments[2] == "T" || instru.arguments[2] == "t"){
								robot.setT(robot.getP() - 	Integer.valueOf(instru.arguments[1]));
								break;
							}
							System.out.println("COPY: wrong label name");
						
							break;
						
						case ("p"):
							if(instru.arguments[2] == "P" || instru.arguments[2] == "p"){
								robot.setP(robot.getP() - 	Integer.valueOf(instru.arguments[1]));
								break;
							}
							if(instru.arguments[2] == "T" || instru.arguments[2] == "t"){
								robot.setT(robot.getP() - 	Integer.valueOf(instru.arguments[1]));
								break;
							}
							System.out.println("COPY: wrong label name");
						
							break;
						
						case ("T"):
							if(instru.arguments[2] == "P" || instru.arguments[2] == "p"){
								robot.setP(robot.getT() - 	Integer.valueOf(instru.arguments[1]));
								break;
							}
							if(instru.arguments[2] == "T" || instru.arguments[2] == "t"){
								robot.setT(robot.getT() - 	Integer.valueOf(instru.arguments[1]));
								break;
							}
							System.out.println("COPY: wrong label name");
						
							break;
							
						case ("t"):
							if(instru.arguments[2] == "P" || instru.arguments[2] == "p"){
								robot.setP(robot.getT() - 	Integer.valueOf(instru.arguments[1]));
								break;
							}
							if(instru.arguments[2] == "T" || instru.arguments[2] == "t"){
								robot.setT(robot.getT() - 	Integer.valueOf(instru.arguments[1]));
								break;
							}
							System.out.println("COPY: wrong label name");
					
							break;
						
						default:
							System.out.println("COPY: wrong label name");
						
							break;
					}
				}else{
					System.out.println("COPY: wrong argument type");
				
				}
			}
			if (l==1){
				//un seul argument addition sur p pa default
				if (isNumeric(instru.arguments[0])){
					robot.setP(robot.getP() - 	Integer.valueOf(instru.arguments[1]));
				}
				else{
					System.out.println("COPY: wrong argument type");
				
				}
			}	
		}
    }
    
	@SuppressWarnings("unused")
	private static void executerTest(Robot robot, Instruction instru){
		int l = instru.arguments.length;
		if (l != 3){
			System.out.println("COPY: wrong arguments number");
		
		}
		switch (instru.arguments[1]){
			case "=":
				if (instru.arguments[0] == "X" || instru.arguments[0] == "x"){
					robot.setTest(Integer.valueOf(instru.arguments[2]) == robot.getX());
					break;
				}
				if (instru.arguments[0] == "T" || instru.arguments[0] == "t"){
					robot.setTest(Integer.valueOf(instru.arguments[2]) == robot.getT());
					break;
				}
				else{
					System.out.println("Test: wrong label name");
					break;
				}
			
			case "<":
				if (instru.arguments[0] == "X" || instru.arguments[0] == "x"){
					robot.setTest(Integer.valueOf(instru.arguments[2]) < robot.getX());
					break;
				}
				if (instru.arguments[0] == "T" || instru.arguments[0] == "t"){
					robot.setTest(Integer.valueOf(instru.arguments[2]) < robot.getT());
					break;
				}
				else{
					System.out.println("Test: wrong label name");
					break;
				}
			
			case ">":
				if (instru.arguments[0] == "X" || instru.arguments[0] == "x"){
					robot.setTest(Integer.valueOf(instru.arguments[2]) > robot.getX());
					break;
				}
				if (instru.arguments[0] == "T" || instru.arguments[0] == "t"){
					robot.setTest(Integer.valueOf(instru.arguments[2]) > robot.getT());
					break;
				}
				else{
					System.out.println("Test: wrong label name");
					break;
				}
			default:
				System.out.println("Test: wrong operation");
		}

	}
	private static void executerTJump(Robot robot, Instruction instru){

    }
    private static void executerFJump(Robot robot, Instruction instru){
		
    }

	private static void executerJump(Robot robot, Instruction instru){
		
	}

    private static void executerLink(Robot robot, Instruction instru, Map map, boolean oneEditorIsEmpty){
		int l = instru.arguments.length;
		if (l != 1){
			System.out.println("COPY: wrong arguments number");
		
    	}
		else{
			ArrayList<Integer> link = map.terrains[robot.getX()][robot.getY()].getEntiers();
			if (link.contains(Integer.valueOf(instru.arguments[0]))){
				switch (Integer.valueOf(instru.arguments[0])){
					case (1):
						/*
						 * deplacement vers le haut du robot
						 * vérifie d'abord si la valeur getX() du robot après décrémentation est 
						 * égal à -1 ou si la plateforme de coordonnées [robot.getX() - 1][robot.getY()] 
						 * contient un robot
						 */

						//
						if(robot.getX() - 1 == -1 || (map.terrains[robot.getX() - 1][robot.getY()].EstObstacle() && oneEditorIsEmpty)){
							System.err.println("Vous êtes à la limite du terrain.");
							return;
						}
						map.terrains[robot.getX()][robot.getY()].setEstObstacle(false);

						robot.setX(robot.getX() - 1);
						map.terrains[robot.getX()][robot.getY()].setEstObstacle(true);

						break;
					
					case (2):
						//deplacement vers le droite
						if(robot.getY() + 1 == 5 || (map.terrains[robot.getX()][robot.getY() + 1].EstObstacle() && oneEditorIsEmpty)){
							System.err.println("Vous êtes à la limite du terrain.");
							return;
						}

						map.terrains[robot.getX()][robot.getY()].setEstObstacle(false);

						robot.setY(robot.getY()+1);
						map.terrains[robot.getX()][robot.getY()].setEstObstacle(true);

						break;
					
					case (3):
						//deplacement vers le bas
						if(robot.getX() + 1 == 5 || (map.terrains[robot.getX() + 1][robot.getY()].EstObstacle() && oneEditorIsEmpty)){
							System.err.println("Vous êtes à la limite du terrain.");
							return;
						}

						map.terrains[robot.getX()][robot.getY()].setEstObstacle(false);

						robot.setX(robot.getX()+1);
						map.terrains[robot.getX()][robot.getY()].setEstObstacle(true);

						break;
					
					case (4):
						//deplacement vers la gauche
						if(robot.getY() - 1 == -1 || (map.terrains[robot.getX()][robot.getY() - 1].EstObstacle() && oneEditorIsEmpty)){
							System.err.println("Vous êtes à la limite du terrain.");
							return;
						}

						map.terrains[robot.getX()][robot.getY()].setEstObstacle(false);

						robot.setY(robot.getY()-1);
						map.terrains[robot.getX()][robot.getY()].setEstObstacle(true);

						break;
					
					default:
						System.out.println("Link: wrong link number");
			
						break;
				}
			}
		}
	}
    public static boolean isNumeric(String str){
    	try{
		Double.parseDouble(str);
		return true;
	} catch(NumberFormatException e){
		return false;
	}
    }
}
