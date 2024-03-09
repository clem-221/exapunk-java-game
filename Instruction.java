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
<<<<<<< HEAD
		case "JUMP":
        		executerJump(robot, instru.arguments);
=======
        	case "JUMP":
        		executerJump(robot, instru);
>>>>>>> aac11cf16a9a27564878af4d4d1761d35061b4b2
        		break;
        	case "FJMP":
        		executerFJump(robot, instru);
        		break;
        	case "LINK":
        		executerLink(robot, instru, map);
        		break;
			case "TJUMP":
				executerTJump(robot, instru);
				break;
        	default: System.out.println("Erreur : Action non reconnue : " + instru.action);
        }
    }
    
    //Methodes pour les actions 
    private static void executerCopy(Robot robot, Instruction instru){
		int l = instru.arguments.length;
		if (l != 2){
			System.out.println("COPY: wrong arguments number");
			robot.changeStatus();
		}
		else{
<<<<<<< HEAD
			if (isNumeric(arguments[1])){
				switch (arguments[0]){
=======
			if (Character.isNumeric(instru.arguments[1])){
				switch (instru.arguments[0]){
>>>>>>> aac11cf16a9a27564878af4d4d1761d35061b4b2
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
    private static void executerAdd(Robot robot, Instruction instru){
		int l = instru.arguments.length;
		if (l != 3 || l!= 1){
			System.out.println("COPY: wrong arguments number");
			robot.changeStatus();
        }
		else{
			if(l==3){
<<<<<<< HEAD
				if (isNumeric(arguments[1])){
=======
				if (Character.isNumeric(instru.arguments[1])){
>>>>>>> aac11cf16a9a27564878af4d4d1761d35061b4b2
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
							robot.changeStatus();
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
							robot.changeStatus();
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
							robot.changeStatus();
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
<<<<<<< HEAD
				if (isNumeric(arguments[0])){
					robot.setP(robot.getP() + 	Integer.valueOf(arguments[1]));
=======
				if (Character.isNumeric(instru.arguments[0])){
					robot.setP(robot.getP() + 	Integer.valueOf(instru.arguments[1]));
>>>>>>> aac11cf16a9a27564878af4d4d1761d35061b4b2
				}
				else{
					System.out.println("COPY: wrong argument type");
					robot.changeStatus();
				}
			}	
		}
	}
    private static void executerMultiply(Robot robot, Instruction instru){
		int l = instru.arguments.length;
		if (l != 3 || l!= 1){
			System.out.println("COPY: wrong arguments number");
			robot.changeStatus();
        }
		else{
			if(l==3){
<<<<<<< HEAD
				if (isNumeric(arguments[1])){
=======
				if (Character.isNumeric(instru.arguments[1])){
>>>>>>> aac11cf16a9a27564878af4d4d1761d35061b4b2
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
							robot.changeStatus();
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
							robot.changeStatus();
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
							robot.changeStatus();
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
<<<<<<< HEAD
				if (isNumeric(arguments[0])){
					robot.setP(robot.getP() * 	Integer.valueOf(arguments[1]));
=======
				if (Character.isNumeric(instru.arguments[0])){
					robot.setP(robot.getP() * 	Integer.valueOf(instru.arguments[1]));
>>>>>>> aac11cf16a9a27564878af4d4d1761d35061b4b2
				}
				else{
					System.out.println("COPY: wrong argument type");
					robot.changeStatus();
				}
			}	
		}
    }
    private static void executerSubstract(Robot robot, Instruction instru){
		int l = instru.arguments.length;
		if (l != 3 || l!= 1){
			System.out.println("COPY: wrong arguments number");
			robot.changeStatus();
        }
		else{
			if(l==3){
<<<<<<< HEAD
				if (isNumeric(arguments[1])){
=======
				if (Character.isNumeric(instru.arguments[1])){
>>>>>>> aac11cf16a9a27564878af4d4d1761d35061b4b2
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
							robot.changeStatus();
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
							robot.changeStatus();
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
							robot.changeStatus();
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
<<<<<<< HEAD
				if (isNumeric(arguments[0])){
					robot.setP(robot.getP() - 	Integer.valueOf(arguments[1]));
=======
				if (Character.isNumeric(instru.arguments[0])){
					robot.setP(robot.getP() - 	Integer.valueOf(instru.arguments[1]));
>>>>>>> aac11cf16a9a27564878af4d4d1761d35061b4b2
				}
				else{
					System.out.println("COPY: wrong argument type");
					robot.changeStatus();
				}
			}	
		}
    }
    
	private static void executerTest(Robot robot, Instruction instru){
		int l = instru.arguments.length;
		if (l != 3){
			System.out.println("COPY: wrong arguments number");
			robot.changeStatus();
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

    private static void executerLink(Robot robot, Instruction instru, Map map){
		int l = instru.arguments.length;
		if (l != 1){
			System.out.println("COPY: wrong arguments number");
			robot.changeStatus();
    	}
		else{
<<<<<<< HEAD
			ArrayList<Integer> link = map.terrains[robot.getX()][robot.getY()].getEntiers();
			if (link.contains(arguments[0])){
				switch (Integer.valueOf(arguments[0])){
=======
			ArrayList<Integer> link = map.terrains[robot.getX()][robot.getY()].getEntiers;
			if (link.contains(instru.arguments[0])){
				switch (instru.arguments[0]){
>>>>>>> aac11cf16a9a27564878af4d4d1761d35061b4b2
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
