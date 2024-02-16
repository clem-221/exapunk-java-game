package exapunks;
import exapunks.Instruction;

public class GameLogic {
		private  Robot robot;
		private Joueur joueur;
		private Map map;
		
		public GameLogic(Robot robot, Joueur joueur, Map map) {
			this.robot = robot;
			this.joueur = joueur;
			this.map = map;
		}
		
		public void runGame(String instructions) {
			//decoupe chaque bloc d'instruction en lignes
			String[] instructionArray = instructions.split("\n");
		
		for (String instruction : instructionArray) {
			//découpe chaque instruction en mots 
			String[] parts = instructions.split("\\s+");
		//verifier le type d'instruction (vide ou pas)
		if (parts.length > 0) {
			Instruction.execute(parts, robot);
		} else {
					System.out.println("Erreur : Type d'instrcution incorrect : " + parts[0]);
			}
			
			displayPosition();
		}
	}
	
	private void displayPosition() {
		//permet d'afficher la position actuelle du robot
		System.out.println("Position actuelle du robot : (" + robot.getX() + ", " + robot.getY() + ")");
	}
}
