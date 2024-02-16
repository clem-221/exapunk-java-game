package exapunks;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
		    RobotMemoryModel memoryModel = new RobotMemoryModel();
		    /*crée deux instances de la classe Robot avec des coordonnes initiales */
		    Robot robot1 = new Robot(0, 0);
		    Robot robot2 = new Robot(0, 0); 
		   // ajoute les robots au modele de memoire
		    memoryModel.addRobot(robot1);
		    memoryModel.addRobot(robot2);
		    
		   // crée une instance de la classe Gamelogic avec les 2 robots
		    GameLogic gameLogic1 = new GameLogic(robot1)
		    GameLogic gameLogic2 = new GameLogic(robot2)
		//lire l'entrée de l'utilisateur
		    Scanner scanner1 = new Scanner(System.in);
		// Demande au joueur d'entrer une instruction
		    System.out.println("entrez l'instruction de deplacement du robot 1 : ");
		    System.out.println("entrez 'EXIT' pour quitter");
		//lis l'instruction du joueur pour le robot 1 
		    while(true) {
		    	String instruction = scanner1.nextLine().toUpperCase();
			//verifie si le joueur veux quitter
		    	if (instruction.equals("Exit")) {
		    		break;
		    	}
	// Utilise split pour decouper le code assembleur en lignes
	String[] instructions = instruction.split("\n");      	
			//execute chaque instruction entrée par l'utilisateur
		    	for (String singleInstruction : instruction) {
		    	//execute la logique du jeu avec l'instrcution
		    	gameLogic1.runGame(singleInstruction);
			//affcihe la position mise à jour du robot 
		    	System.out.println("POSITION ACTUELLE DU ROBOT 1: x= " + robot1.getX() + ",y = " + robot1.getY());
		    	
		    	}
		    }
		    
		    scanner1.close();
		
		Sacnner sacnner2 = new Scanner(System.in);
		System.out.println("entrez l'instruction de deplacement du robot 2 : ");
		    System.out.println("entrez 'EXIT' pour quitter");
		//lis l'instruction du joueur pour le robot 2    
		    while(true) {
		    	String instruction = scanner2.nextLine().toUpperCase();
			//verifie si le joueur veux quitter
		    	if (instruction.equals("Exit")) {
		    		break;
		    	}		
		    //Meme chose mais cette fois ci pour le robot 2
		    string[] instructions = instruction.split("\n");
		    for (String singleInstruction : instruction) {
		    	gameLogic2.runGame(singleInstruction);
		    	System.out.println("POSITION ACTUELLE DU ROBOT 2: x= " + robot2.getX() + ",y = " + robot2.getY());
		    }
        	}
        	//ferme le scanner
        	scanner2.close();
	}
}

