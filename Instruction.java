package exapunks;

public class Instruction {
    private String action;
    private String[] arguments;

    public Instruction(String action, String[] arguments) {
        this.action = action;
        this.arguments = arguments;
    }
	public static void execute(String[] parts, Robot robot) {
		if (parts.length > 0) {
			String action = parts[0];
			String[] argument = new String[parts.length - 1];
			
			//copier les arguments de parts dans le tableau d'arguments
			System.arraycopy(parts, 1, arguments, 0, arguments.length);
			//créer une instance d'instruction et l'executer
			Instruction instruction = new Instruction(action, arguments);
			instruction.executer(robot);
		} else {
			System.out.println("erreur : type d'instrcution incorrect : " + parts[0]);
		}
	}

    public void executer(Robot robot) {
        switch (action) {
			case "COPY":
        		executerCopy(robot);
        		break;
        	case "ADDI":
        		executerAdd(robot);
        		break;
        	case "MULI":
        		executerMultiply(robot);
        		break;
        	case "SUBI":
        		executerSubstract(robot);
        		break;
        	case "JUMP":
        		executerJump(robot);
        		break;
        	case "FJMP":
        		executerFJump(robot);
        		break;
        	case "LINK":
        		executerLink(robot);
        		break;
        	default: System.out.println("Erreur : Action non reconnue : " + action);
        }
    }
    
    //Methodes pour les actions 
    private void executerCopy(Robot robot){
    
    } 
    private void executerAdd(Robot robot){
    
    }
    private void executerMultiply(Robot robot){
    
    }
    private void executerSubstract(Robot robot){
    
    }
    private void executerJump(Robot robot, int n){
    
    }
    private void executerFJump(Robot robot, int n){
    
    }
    private void executerLink(Robot robot){
    
    }
}
