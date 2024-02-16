package exapunks;

public class Instruction {
    private String action;
    private String[] arguments;

    public Instruction(String action, String[] arguments) {
        this.action = action;
        this.arguments = arguments;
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
        }
    }
}
