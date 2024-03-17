package exapunks;

public class Main {
	public static void main(String[] args) {

		Map map = new Map(5,5);
		Robot bot1 = new Robot(map.getX1(),map.getY1(),null,0);
		Robot bot2 = new Robot(map.getX2(),map.getY2(),null,0);
		Exapunk jeu = new Exapunk(bot1, bot2, map);

		while(!GameLogic.winCondition(bot1, bot2, jeu.map)){
			System.out.print(" ");
		}
		jeu.afficherMessage("Mission accomplie");
	}
}
		

