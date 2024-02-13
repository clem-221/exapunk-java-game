package exapunks;

public class GameLogic {
    public static void main(String[] args) {
        RobotMemoryModel memoryModel = new RobotMemoryModel();
        Robot robot = new Robot(0, 0);
        memoryModel.addRobot(robot);
        
        memoryModel.executeInstruction("RIGHT", robot);
        // Continuer avec la logique du jeu, exécuter d'autres instructions, etc.
    }
}