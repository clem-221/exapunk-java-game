package exapunks;

public class Map {
    public Terrain[][] terrains;
    
    
    //position initiale des deux robots
    public int x1 = 0;
    public int y1 = 0;
    public int x2 = 3;
    public int y2 = 1;

    public Map(int largeur, int hauteur) {
        terrains = new Terrain[hauteur][largeur];
        // Initialisation du niveau avec des terrains vides par défaut
        for (int i = 0; i < hauteur; i++) {
            for (int j = 0; j < largeur; j++) {
                terrains[i][j] = new Terrain(false,i,j); // Terrain vide par défaut
            }
        }
        terrains[x1][y1].setEstObstacle(true);
        terrains[x2][y2].setEstObstacle(true);

    }

    // Méthode pour charger un niveau avec des obstacles et un objectif
    public void chargerNiveau() {
        // Exemple de génération ou de chargement de niveau
        // Ici, on définit simplement quelques terrains de manière arbitraire
    }

    public int getX1(){
        return x1;
    }

    public int getY1(){
        return y1;
    }

    public int getX2(){
        return x2;
    }

    public int getY2(){
        return y2;
    }
    // Méthode pour afficher la carte dans la console
    public void afficher() {
        for (Terrain[] ligne : terrains) {
            for (Terrain terrain : ligne) {
                if (terrain.isEstObstacle()) {
                    System.out.print("#"); // Afficher un obstacle
                } else {
                    System.out.print(" "); // Afficher un espace vide
                }
            }
            System.out.println();
        }
    }

    public void setX1(int x1) {
        this.x1 = x1;
    }

    public void setY1(int y1) {
        this.y1 = y1;
    }

    public void setX2(int x2) {
        this.x2 = x2;
    }

    public void setY2(int y2) {
        this.y2 = y2;

    }
}
