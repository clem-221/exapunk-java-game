package exapunks;

import java.io.File;

class Robot {
    private int x;
    private int y;
    private int p;
    private File file;
    private int t; 
    
    public Robot(int x, int y, int p, File file, int t) {
        this.x = x;
        this.y = y;
        this.p = p;
        this.file = file;
        this.t = t;
    }
    
    public int getX(){
        return x;
    }

    public int getY(){
        return y;
    }

    public int getP(){
        return p;
    }

    public void setX(int x){
        this.x = x;
    }

    public void setY(int y){
        this.y = y;
    }
    
}

