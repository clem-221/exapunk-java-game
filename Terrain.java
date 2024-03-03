package exapunks;

import java.util.ArrayList;
public class Terrain {
    private boolean estObstacle;

    public Terrain(boolean estObstacle) {
        this.estObstacle = estObstacle;
    }
}import java.util.ArrayList;

public class Terrain {
    private boolean estObstacle;
    private ArrayList<Integer> entiers;

    public Terrain(boolean estObstacle) {
        this.estObstacle = estObstacle;
        this.entiers = new ArrayList<>();
        for (int i = 0; i <= 3; i++) {
            entiers.add(i);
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
