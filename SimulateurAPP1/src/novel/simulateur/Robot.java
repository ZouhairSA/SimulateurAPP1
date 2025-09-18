package novel.simulateur;

public class Robot {
    private int ligne;
    private int colonne;
    private String direction; // "EST", "SUD", "OUEST", "NORD"

    public Robot(int ligne, int colonne) {
        this.ligne = ligne;
        this.colonne = colonne;
        this.direction = "EST";
    }

    public void avancer() {
        switch (direction) {
            case "EST":  colonne++; break;
            case "OUEST": colonne--; break;
            case "NORD": ligne--; break;
            case "SUD":  ligne++; break;
        }
    }

    public void tournerDroite() {
        switch (direction) {
            case "EST": direction = "SUD"; break;
            case "SUD": direction = "OUEST"; break;
            case "OUEST": direction = "NORD"; break;
            case "NORD": direction = "EST"; break;
        }
    }

    public boolean isSurVictime(Terrain terrain) {
        return terrain.hasVictime(ligne, colonne);
    }

    // retourne 0 = Léger, 1 = Moyen, 2 = Grave
    public int detecterGravite() {
        return new java.util.Random().nextInt(3);
    }

    public int getLigne() { return ligne; }
    public int getColonne() { return colonne; }

    public String positionString() {
        return "(" + ligne + ", " + colonne + ") direction : " + direction;
    }
}
