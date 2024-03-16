package exapunks;

import java.util.ArrayList;

public class Terrain {
    private boolean estObstacle;
    private ArrayList<Integer> entiers;

    public Terrain(boolean estObstacle,int x,int y) {
        this.estObstacle = estObstacle;
        this.entiers = new ArrayList<>();
        for (int i = 1; i <= 4; i++) {
            if(y==0){
                switch(x){
                    case 0:
                        if (i==2 || i==3)
                            entiers.add(i);
                        break;
                    case 4:
                        if (i==3 || i==4)
                            entiers.add(i);
                        break;
                    default:
                        if (i==2 || i==3 || i==4)
                            entiers.add(i);
                        break;        
                }
            }
            if (x==0){
                switch(y){
                    case 4:
                        if(i==1||i==2)
                            entiers.add(i);
                        break;
                    case 0:
                        if (i==2 || i==3)
                            entiers.add(i);
                        break;
                    default:
                        if (i==1||i==2||i==3)
                            entiers.add(i);
                        break;
                }
            }
            if(y==4){
                switch(x){
                    case 4:
                        if(i==1||i==4)
                            entiers.add(i);
                        break;
                    case 0:
                        if(i==1||i==2)
                            entiers.add(i);
                        break;    
                    default:
                        if(i==1||i==2||i==4)
                            entiers.add(i);
                        break;
                }
            }
            if(x==4){
                switch(y){
                    case 0:
                        if (i==3 || i==4)
                            entiers.add(i);
                        break;
                    case 4:
                        if(i==1||i==4)
                            entiers.add(i);
                        break;
                    default:
                        if(i==1||i==3||i==4)
                            entiers.add(i);
                        break;
                        
                }
            }
            if(x!=0 && x!=4 && y!=0 && y!=4){
                entiers.add(i);
            }
    }
}

    public boolean isEstObstacle() {
        return estObstacle;
    }

    public void setEstObstacle(boolean estObstacle) {
        this.estObstacle = estObstacle;
    }

    public ArrayList<Integer> getEntiers() {
        return entiers;
    }

    public void setEntiers(ArrayList<Integer> entiers) {
        this.entiers = entiers;
    }
}
