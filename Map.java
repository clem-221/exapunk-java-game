package exapunks;

public class Map {
    public Terrain[][] terrains;
    
    
    //position initiale des deux robots
    public int x1;
    public int y1;
    public int x2 = 2;
    public int y2 = 2;

    public Map(int largeur, int hauteur) {
        terrains = new Terrain[hauteur][largeur];
        // Initialisation du niveau avec des terrains vides par défaut
        for (int i = 0; i < hauteur; i++) {
            for (int j = 0; j < largeur; j++) {
                terrains[i][j] = new Terrain(false); // Terrain vide par défaut
            }
        }
        terrains[x1][y1].setEstObstacle(true);
        terrains[x2][y2].setEstObstacle(true);

    }

    // Méthode pour charger un niveau avec des obstacles et un objectif
    public void chargerNiveau() {
        // Exemple de génération ou de chargement de niveau
        // Ici, on définit simplement quelques terrains de manière arbitraire
        terrains[1][1] = new Terrain(true);
        terrains[2][2] = new Terrain(true);
        terrains[3][3] = new Terrain(false);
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
}
