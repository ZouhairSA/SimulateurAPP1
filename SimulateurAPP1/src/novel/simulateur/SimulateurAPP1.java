package novel.simulateur;

import javax.swing.JOptionPane;
import java.util.Scanner;

public class SimulateurAPP1 {
    public static void main(String[] args) {
        // 1) Choix de la langue
        // Option A: éditer ici (0=FR,1=EN,2=ES,3=AR)
        int langue = Langues.FR;

        // Option B (décommenter pour choix via console):
        /*
        Scanner sc = new Scanner(System.in);
        System.out.println("Choisir langue: 0=FR 1=EN 2=ES 3=AR");
        langue = sc.nextInt();
        */

        Langues L = new Langues(langue);

        // 2) Créer terrain et placer victimes (ici 1 ligne, 5 colonnes exemple)
        Terrain terrain = new Terrain(1, 5);
        // placer manuellement des victimes (tu peux modifier ces lignes)
        terrain.placerVictime(0, 0);
        terrain.placerVictime(0, 2);

        // Si tu veux victimes aléatoires (Variante 2) : entre 1 et 6
        /*
        java.util.Random r = new java.util.Random();
        int nbVictimes = 1 + r.nextInt(6); // 1..6
        for (int i = 0; i < nbVictimes; i++) {
            int c = r.nextInt(5); // colonne 0..4
            terrain.placerVictime(0, c);
        }
        */

        // 3) Créer robot et parcourir la 1ère ligne
        Robot robot = new Robot(0, 0);
        int nbCols = terrain.getNbColonnes();

        for (int step = 0; step < nbCols; step++) {
            // Affichage console
            System.out.println("Robot en position : " + robot.positionString());

            // Si victime sur la case
            if (robot.isSurVictime(terrain)) {
                int g = robot.detecterGravite();
                String grav = L.graviteLabel(g);
                String msgConsole = L.t("victime_detectee") + " " + L.t("gravite_prefix") + grav;
                System.out.println(msgConsole);

                // Boîte graphique (JOptionPane)
                JOptionPane.showMessageDialog(null,
                        msgConsole,
                        L.t("victime_detectee"),
                        JOptionPane.WARNING_MESSAGE);

                // retirer la victime pour ne pas la détecter encore
                terrain.enleverVictime(robot.getLigne(), robot.getColonne());
            }

            // avancer
            robot.avancer();
        }

        System.out.println("Fin du parcours.");
    }
}
