package exapunks;

import java.util.ArrayList;
import java.util.ListIterator;
import exapunks.*;


public class Instruction {
    private String action;
    private String[] arguments;

    public Instruction(String action, String[] arguments) {
        this.action = action;
        this.arguments = arguments;
    }
	
    public static void executeInstruction(Robot robot, Instruction instru, Map map) {
        
		switch (instru.action) {
			case "COPY":
        		executerCopy(robot, instru.arguments);
        		break;
        	case "ADDI":
        		executerAdd(robot, instru.arguments);
        		break;
        	case "MULI":
        		executerMultiply(robot, instru.arguments);
        		break;
        	case "SUBI":
        		executerSubstract(robot, instru.arguments);
        		break;
		case "JUMP":
        		executerJump(robot, instru.arguments);
        		break;
        	case "FJMP":
        		executerFJump(robot, instru.arguments);
        		break;
        	case "LINK":
        		executerLink(robot, instru.arguments, map);
        		break;
        	default: System.out.println("Erreur : Action non reconnue : " + instru.action);
        }
    }
    
    //Methodes pour les actions 
    private static void executerCopy(Robot robot, String[] arguments){
		int l = arguments.length;
		if (l != 2){
			System.out.println("COPY: wrong arguments number");
			robot.changeStatus();
		}
		else{
			if (isNumeric(arguments[1])){
				switch (arguments[0]){
					case ("P"):
						robot.setP(Integer.valueOf(arguments[1]));
						break;
					
					case ("p"):
						robot.setP(Integer.valueOf(arguments[1]));
						break;
					
					case ("T"):
						robot.setT(Integer.valueOf(arguments[1]));
						break;
					
					case ("t"):
						robot.setT(Integer.valueOf(arguments[1]));
						break;
					
					default:
						System.out.println("COPY: wrong label name");
						robot.changeStatus();
						break;
				}
			}
			else{
				System.out.println("COPY: wrong argument type");
				robot.changeStatus();
			}
		}
    } 
    private static void executerAdd(Robot robot, String[] arguments){
		int l = arguments.length;
		if (l != 3 || l!= 1){
			System.out.println("COPY: wrong arguments number");
			robot.changeStatus();
        }
		else{
			if(l==3){
				if (isNumeric(arguments[1])){
					/*additionne le label de l'argument 1 avec la valeur de l'argument 2 
					et on stocke le resultat dans le label de l'argument 3*/
					switch (arguments[0]){
						case ("P"):
							if(arguments[2] == "P" || arguments[2] == "p"){
								robot.setP(robot.getP() + 	Integer.valueOf(arguments[1]));
								break;
							}
							if(arguments[2] == "T" || arguments[2] == "t"){
								robot.setT(robot.getP() + 	Integer.valueOf(arguments[1]));
								break;
							}
							System.out.println("COPY: wrong label name");
							robot.changeStatus();
							break;
						
						case ("p"):
							if(arguments[2] == "P" || arguments[2] == "p"){
								robot.setP(robot.getP() + 	Integer.valueOf(arguments[1]));
								break;
							}
							if(arguments[2] == "T" || arguments[2] == "t"){
								robot.setT(robot.getP() + 	Integer.valueOf(arguments[1]));
								break;
							}
							System.out.println("COPY: wrong label name");
							robot.changeStatus();
							break;
						
						case ("T"):
							if(arguments[2] == "P" || arguments[2] == "p"){
								robot.setP(robot.getT() + 	Integer.valueOf(arguments[1]));
								break;
							}
							if(arguments[2] == "T" || arguments[2] == "t"){
								robot.setT(robot.getT() + 	Integer.valueOf(arguments[1]));
								break;
							}
							System.out.println("COPY: wrong label name");
							robot.changeStatus();
							break;
							
						case ("t"):
							if(arguments[2] == "P" || arguments[2] == "p"){
								robot.setP(robot.getT() + 	Integer.valueOf(arguments[1]));
								break;
							}
							if(arguments[2] == "T" || arguments[2] == "t"){
								robot.setT(robot.getT() + 	Integer.valueOf(arguments[1]));
								break;
							}
							System.out.println("COPY: wrong label name");
							robot.changeStatus();
							break;
						
						default:
							System.out.println("COPY: wrong label name");
							robot.changeStatus();
							break;
					}
				}else{
					System.out.println("COPY: wrong argument type");
					robot.changeStatus();
				}
			}
			if (l==1){
				//un seul argument addition sur p pa default
				if (isNumeric(arguments[0])){
					robot.setP(robot.getP() + 	Integer.valueOf(arguments[1]));
				}
				else{
					System.out.println("COPY: wrong argument type");
					robot.changeStatus();
				}
			}	
		}
	}
    private static void executerMultiply(Robot robot, String[] arguments){
		int l = arguments.length;
		if (l != 3 || l!= 1){
			System.out.println("COPY: wrong arguments number");
			robot.changeStatus();
        }
		else{
			if(l==3){
				if (isNumeric(arguments[1])){
					/*multiplie le label de l'argument 1 avec la valeur de l'argument 2 
					et on stocke le resultat dans le label de l'argument 3*/
					switch (arguments[0]){
						case ("P"):
							if(arguments[2] == "P" || arguments[2] == "p"){
								robot.setP(robot.getP() * 	Integer.valueOf(arguments[1]));
								break;
							}
							if(arguments[2] == "T" || arguments[2] == "t"){
								robot.setT(robot.getP() * 	Integer.valueOf(arguments[1]));
								break;
							}
							System.out.println("COPY: wrong label name");
							robot.changeStatus();
							break;
						
						case ("p"):
							if(arguments[2] == "P" || arguments[2] == "p"){
								robot.setP(robot.getP() * 	Integer.valueOf(arguments[1]));
								break;
							}
							if(arguments[2] == "T" || arguments[2] == "t"){
								robot.setT(robot.getP() * 	Integer.valueOf(arguments[1]));
								break;
							}
							System.out.println("COPY: wrong label name");
							robot.changeStatus();
							break;
						
						case ("T"):
							if(arguments[2] == "P" || arguments[2] == "p"){
								robot.setP(robot.getT() * 	Integer.valueOf(arguments[1]));
								break;
							}
							if(arguments[2] == "T" || arguments[2] == "t"){
								robot.setT(robot.getT() * 	Integer.valueOf(arguments[1]));
								break;
							}
							System.out.println("COPY: wrong label name");
							robot.changeStatus();
							break;
							
						case ("t"):
							if(arguments[2] == "P" || arguments[2] == "p"){
								robot.setP(robot.getT() * 	Integer.valueOf(arguments[1]));
								break;
							}
							if(arguments[2] == "T" || arguments[2] == "t"){
								robot.setT(robot.getT() * 	Integer.valueOf(arguments[1]));
								break;
							}
							System.out.println("COPY: wrong label name");
							robot.changeStatus();
							break;
						
						default:
							System.out.println("COPY: wrong label name");
							robot.changeStatus();
							break;
					}
				}else{
					System.out.println("COPY: wrong argument type");
					robot.changeStatus();
				}
			}
			if (l==1){
				//un seul argument addition sur p pa default
				if (isNumeric(arguments[0])){
					robot.setP(robot.getP() * 	Integer.valueOf(arguments[1]));
				}
				else{
					System.out.println("COPY: wrong argument type");
					robot.changeStatus();
				}
			}	
		}
    }
    private static void executerSubstract(Robot robot, String[] arguments){
		int l = arguments.length;
		if (l != 3 || l!= 1){
			System.out.println("COPY: wrong arguments number");
			robot.changeStatus();
        }
		else{
			if(l==3){
				if (isNumeric(arguments[1])){
					/*soustrait le label de l'argument 1 avec la valeur de l'argument 2 
					et on stocke le resultat dans le label de l'argument 3*/
					switch (arguments[0]){
						case ("P"):
							if(arguments[2] == "P" || arguments[2] == "p"){
								robot.setP(robot.getP() - 	Integer.valueOf(arguments[1]));
								break;
							}
							if(arguments[2] == "T" || arguments[2] == "t"){
								robot.setT(robot.getP() - 	Integer.valueOf(arguments[1]));
								break;
							}
							System.out.println("COPY: wrong label name");
							robot.changeStatus();
							break;
						
						case ("p"):
							if(arguments[2] == "P" || arguments[2] == "p"){
								robot.setP(robot.getP() - 	Integer.valueOf(arguments[1]));
								break;
							}
							if(arguments[2] == "T" || arguments[2] == "t"){
								robot.setT(robot.getP() - 	Integer.valueOf(arguments[1]));
								break;
							}
							System.out.println("COPY: wrong label name");
							robot.changeStatus();
							break;
						
						case ("T"):
							if(arguments[2] == "P" || arguments[2] == "p"){
								robot.setP(robot.getT() - 	Integer.valueOf(arguments[1]));
								break;
							}
							if(arguments[2] == "T" || arguments[2] == "t"){
								robot.setT(robot.getT() - 	Integer.valueOf(arguments[1]));
								break;
							}
							System.out.println("COPY: wrong label name");
							robot.changeStatus();
							break;
							
						case ("t"):
							if(arguments[2] == "P" || arguments[2] == "p"){
								robot.setP(robot.getT() - 	Integer.valueOf(arguments[1]));
								break;
							}
							if(arguments[2] == "T" || arguments[2] == "t"){
								robot.setT(robot.getT() - 	Integer.valueOf(arguments[1]));
								break;
							}
							System.out.println("COPY: wrong label name");
							robot.changeStatus();
							break;
						
						default:
							System.out.println("COPY: wrong label name");
							robot.changeStatus();
							break;
					}
				}else{
					System.out.println("COPY: wrong argument type");
					robot.changeStatus();
				}
			}
			if (l==1){
				//un seul argument addition sur p pa default
				if (isNumeric(arguments[0])){
					robot.setP(robot.getP() - 	Integer.valueOf(arguments[1]));
				}
				else{
					System.out.println("COPY: wrong argument type");
					robot.changeStatus();
				}
			}	
		}
    }
    private static void executerJump(Robot robot, String[] arguments){
    
    }
    private static void executerFJump(Robot robot, String[] arguments){
    
    }
    private static void executerLink(Robot robot, String[] arguments, Map map){
		int l = arguments.length;
		if (l != 1){
			System.out.println("COPY: wrong arguments number");
			robot.changeStatus();
    	}
		else{
			ArrayList<Integer> link = map.terrains[robot.getX()][robot.getY()].getEntiers();
			if (link.contains(arguments[0])){
				switch (Integer.valueOf(arguments[0])){
					case (1):
						//deplacement vers le haut
						robot.setY(robot.getY()+1);
						map.terrains[robot.getX()][robot.getY()-1].setEstObstacle(false);
						map.terrains[robot.getX()][robot.getY()].setEstObstacle(true);
						break;
					
					case (2):
						//deplacement vers le droite
						robot.setX(robot.getX()+1);
						map.terrains[robot.getX()-1][robot.getY()].setEstObstacle(false);
						map.terrains[robot.getX()][robot.getY()].setEstObstacle(true);
						break;
					
					case (3):
						//deplacement vers le bas
						robot.setY(robot.getY()-1);
						map.terrains[robot.getX()][robot.getY()+1].setEstObstacle(false);
						map.terrains[robot.getX()][robot.getY()].setEstObstacle(true);
						break;
					
					case (4):
						//deplacement vers la gauche
						robot.setX(robot.getX()-1);
						map.terrains[robot.getX()+1][robot.getY()].setEstObstacle(false);
						map.terrains[robot.getX()][robot.getY()].setEstObstacle(true);
						break;
					
					default:
						System.out.println("Link: wrong link number");
						robot.changeStatus();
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
