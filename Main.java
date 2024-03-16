package exapunks;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {

	Map map = new Map(5,5);
	Robot bot1 = new Robot(map.getX1(),map.getY1(),null,0);
	Robot bot2 = new Robot(map.getX2(),map.getY2(),null,0);
	Exapunk jeu = new Exapunk(bot1, bot2, map);
	while(!GameLogic.winCondition(bot1, bot2, jeu.map)){
		//jeu.afficherMessage("Echec de la mission\nVeuillez réessayer!");
		
	}
	jeu.afficherMessage("Mission accomplie");
		   /* //RobotMemoryModel memoryModel = new RobotMemoryModel();
		    /*crée deux instances de la classe Robot avec des coordonnes initiales 
		    Robot robot1 = new Robot(0, 0, null,0);
		    Robot robot2 = new Robot(0, 0, null,0); 
		   
		   //ajout de la map 
		   Map map = new Map(5,5);
		    
		   // crée une instance de la classe Gamelogic avec les 2 robots
		    GameLogic gameLogic1 = new GameLogic(robot1, map);
		    GameLogic gameLogic2 = new GameLogic(robot2, map);

//Version textuelle du jeu (avant interface graphique)

		//crée les scanners pour la saisie des instructions des robots
		Scanner scanner1 = new Scanner(System.in);
		Scanner scanner2 = new Scanner(System.in);
		
		//boucle pour la saisie d'instructions et l'execution d'un pas du robot à chaque entrée 
		while (true) {
			//saisie et execution pour le robot 1
			System.out.println("Entrez le code assembleur pour le robot 1 ou 'EXIT' pour quiter : ");
			String instruction1 = scanner1.nextLine().toUpperCase();
			if (instruction1.equals("EXIT")) {
				break;
			}
			gameLogic1.parsing(instruction1, robot1);
			System.out.println("Position actuelle du Robot 1 : x=" + robot1.getX() + ", y = " + robot1.getY());
			
			//saisie et execution pour le robot 2  
		System.out.println("Entrez le code assembleur pour le robot 2 ou 'EXIT' pour quiter : ");
			String instruction2 = scanner2.nextLine().toUpperCase();
			if (instruction2.equals("EXIT")) {
				break;
			}
			gameLogic2.parsing(instruction2, robot2);
			System.out.println("Position actuelle du Robot 2 : x=" + robot2.getX() + ", y = " + robot2.getY());
		}
		
		//ferme les scanners 
		scanner1.close();
		scanner2.close();*/
	}
}
		

