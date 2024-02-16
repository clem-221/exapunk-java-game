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
    }
    
    public void move(String direction) {
        switch (direction) {
            case "UP":
                y -= 1;
                break;
            case "DOWN":
                y += 1;
                break;
            case "LEFT":
                x -= 1;
                break;
            case "RIGHT":
                x += 1;
                break;
            default:
                System.out.println("Direction inconnue: " + direction);
        }
    }
    
    // Getters pour x et y si nécessaire
}
