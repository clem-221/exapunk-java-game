package exapunks;
import java.util.ListIterator;
import java.util.Random;
import exapunks.*;



public class GameLogic {
		
		public static void parsing(String instructions, Robot robot) {
			//decoupe chaque bloc d'instruction en lignes
			String[] instructionArray = instructions.split("\n");
		
		for (String instruction : instructionArray) {
			//découpe chaque instruction en mots 
			String[] parts = instruction.split("\\s+");
		//verifier le type d'instruction (vide ou pas)
			if (parts.length > 0) {
				String action = parts[0];
				String[] argument = new String[parts.length - 1];
				for (int i = 1; i<parts.length; i++){
					argument[i-1] = parts[i];
				}
				Instruction instru = new Instruction(action, argument);
				robot.addInstruction(instru);
				//Instruction.execute(parts, robot);
			} 
			else {
				System.out.println("Erreur : Type d'instruction incorrect : " + parts[0]);
			}
			
		}
	}
		public static void execution(Robot robot1, Robot robot2, Map map, boolean oneEditorIsEmpty){
			//execute toutes les instructions des deux robots
			ListIterator<Instruction> list1 = robot1.getInstruction().listIterator();
			ListIterator<Instruction> list2 = robot2.getInstruction().listIterator();
			while(list1.hasNext()&&list2.hasNext()){
				//génère un nombre aléatoire pour savoir qui agit en premier
				int rand1 = randomGen(1, 100);
				int rand2 = randomGen(1, 100);
				if(rand1<=rand2){
					Instruction.executeInstruction(robot2, list2.next(), map, oneEditorIsEmpty);
					Instruction.executeInstruction(robot1, list1.next(), map, oneEditorIsEmpty);
				}
				else{
					Instruction.executeInstruction(robot1, list1.next(), map, oneEditorIsEmpty);
					Instruction.executeInstruction(robot2, list2.next(), map, oneEditorIsEmpty);
				}
			}
			if (!(list1.hasNext())) {
				while (list2.hasNext()){
					Instruction.executeInstruction(robot2, list2.next(), map, oneEditorIsEmpty);
				}
			}
			if (!(list2.hasNext())) {
				while (list1.hasNext()){
					Instruction.executeInstruction(robot1, list1.next(), map, oneEditorIsEmpty);
				}
			}
		}

		public static void executerUneInstruction(Robot robot1, Robot robot2, Map map, boolean oneEditorIsEmpty){
			//execute une instruction pour chaque robot puis la supprime de la liste
			ListIterator<Instruction> list1 = robot1.getInstruction().listIterator();
			ListIterator<Instruction> list2 = robot2.getInstruction().listIterator();
			if(list1.hasNext() && list2.hasNext()){
				//génère un nombre aléatoire pour savoir qui agit en premier
				int rand1 = randomGen(1, 100);
				int rand2 = randomGen(1, 100);
				if(rand1<=rand2){
					Instruction.executeInstruction(robot2, list2.next(), map, oneEditorIsEmpty);
					Instruction.executeInstruction(robot1, list1.next(), map, oneEditorIsEmpty);
					robot1.removeFirstInstruction();
					robot2.removeFirstInstruction();
				}
				else{
					Instruction.executeInstruction(robot1, list1.next(), map, oneEditorIsEmpty);
					Instruction.executeInstruction(robot2, list2.next(), map, oneEditorIsEmpty);
					robot1.removeFirstInstruction();
					robot2.removeFirstInstruction();
				}
			}else{
				if (!(list1.hasNext())) {
					while (list2.hasNext()){
						Instruction.executeInstruction(robot2, list2.next(), map, oneEditorIsEmpty);
						robot2.removeFirstInstruction();
					}
				}else{
					if (!(list2.hasNext())) {
						while (list1.hasNext()){
							Instruction.executeInstruction(robot1, list1.next(), map, oneEditorIsEmpty);
							robot1.removeFirstInstruction();
						}
					}
				}
			}	
		}

		public static int randomGen(int borneInf, int borneSup){
			Random random = new Random();
 			int nb;
 			nb = borneInf+random.nextInt(borneSup-borneInf);
 			return nb;
		}

		private static void displayPosition(Robot robot) {
			//permet d'afficher la position actuelle du robot
			System.out.println("Position actuelle du robot : (" + robot.getX() + ", " + robot.getY() + ")");
		}

		public static boolean winCondition(Robot robot1, Robot robot2, Map map){
			if(robot1.getX()== map.getX2() && robot1.getY() == map.getY2() && robot2.getX() == map.getX1() && robot2.getY() == map.getY1()){
				return true;
			}
			return false;
		}
	

}
