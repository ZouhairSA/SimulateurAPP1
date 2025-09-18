package novel.simulateur;

public class Terrain {
    private int nbLignes;
    private int nbColonnes;
    private boolean[][] victimes;

    public Terrain(int nbLignes, int nbColonnes) {
        this.nbLignes = nbLignes;
        this.nbColonnes = nbColonnes;
        victimes = new boolean[nbLignes][nbColonnes];
    }

    public void placerVictime(int ligne, int col) {
        if (ligne >= 0 && ligne < nbLignes && col >= 0 && col < nbColonnes) {
            victimes[ligne][col] = true;
        }
    }

    public boolean hasVictime(int ligne, int col) {
        if (ligne < 0 || ligne >= nbLignes || col < 0 || col >= nbColonnes) return false;
        return victimes[ligne][col];
    }

    public void enleverVictime(int ligne, int col) {
        if (ligne >= 0 && ligne < nbLignes && col >= 0 && col < nbColonnes) {
            victimes[ligne][col] = false;
        }
    }

    public int getNbLignes() { return nbLignes; }
    public int getNbColonnes() { return nbColonnes; }
}
