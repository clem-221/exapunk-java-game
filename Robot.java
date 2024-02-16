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
        this.t = t;
        this.file = file;
    }
    
    public getX(){
        return x;
    }

    public getY(){
        return y;
    }

    public getP(){
        return p;
    }

    public setX(int x){
        this.x = x;
    }

    public setY(int y){
        this.y = y;
    }
    // Getters pour x et y si nécessaire
}
