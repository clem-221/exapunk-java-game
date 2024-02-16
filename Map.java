package exapunks;

import java.util.ArrayList;
import java.util.List;

public class Map {
    private Terrain[][] terrains;

    public Map(int largeur, int hauteur) {
        terrains = new Terrain[hauteur][largeur];
        // Initialisation du niveau avec des terrains vides par défaut
        for (int i = 0; i < hauteur; i++) {
            for (int j = 0; j < largeur; j++) {
                terrains[i][j] = new Terrain(TerrainType.VIDE);
            }
        }
    }

    public void chargerNiveau() {
        // Exemple de génération ou de chargement de niveau
        // Ici, nous allons simplement définir quelques murs et un objectif de manière arbitraire
        terrains[1][1] = new Terrain(TerrainType.MUR);
        terrains[2][2] = new Terrain(TerrainType.MUR);
        terrains[3][3] = new Terrain(TerrainType.OBJECTIF);
    }

    // Méthode pour afficher la carte dans la console (pour le debug ou l'affichage texte)
    public void afficher() {
        for (Terrain[] ligne : terrains) {
            for (Terrain terrain : ligne) {
                switch (terrain.getType()) {
                    case VIDE:
                        System.out.print(" ");
                        break;
                    case MUR:
                        System.out.print("#");
                        break;
                    case OBJECTIF:
                        System.out.print("O");
                        break;
                }
            }
            System.out.println();
        }
    }

    // on ajoutera d'autres méthodes apres concertation
}

