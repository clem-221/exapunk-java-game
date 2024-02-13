package exapunks;

class Robot {
    private int x;
    private int y;
    
    public Robot(int startX, int startY) {
        this.x = startX;
        this.y = startY;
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
