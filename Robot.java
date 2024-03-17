package exapunks;

import java.io.File;
import java.util.ArrayList;

public class Robot {
    //coordonées du robot
    private int x;
    private int y;
    //entier privé du robot
    private int p;
    //fichier tenu par le robot
    @SuppressWarnings("unused")
    private File file;
    //entier global a tous les robots
    private int t;
    //True si le robot est en "vie" false sinon 
    private boolean status;

    private boolean test;

    private ArrayList<Instruction> instructions;
    
    public Robot(int x, int y, File file, int t) {
        this.x = x;
        this.y = y;
        this.p = 0;
        this.t = t;
        this.file = file;
        status = true;
        test = false;
        instructions = new ArrayList<>();
    }
    
    public int getX(){
        return x;
    }

    public int getT(){
	    return t;
    }

    public int getY(){
        return y;
    }

    public int getP(){
        return p;
    }   

    public boolean getTest(){
        return test;
    }

    public ArrayList<Instruction> getInstruction(){
        return instructions;
    }

    public boolean getStatus(){
        return status;
    }

    public void setX(int x){
        this.x = x;
    }

    public void setY(int y){
        this.y = y;
    }

    public void setP(int p){
        this.p = p;
    }

    public void setT(int t){
        this.t = t;
    }

    public void changeStatus(){
       this.status = !status;
    }

    public void setTest(boolean test){
        this.test = test;
    }

    public void addInstruction(Instruction instru){
        instructions.add(instru);
    }
    
    public void removeFirstInstruction(){
        instructions.remove(0);
    }

    public void clearInstruction(){
        while(!instructions.isEmpty()){
            instructions.clear();
        }
    }
}
