import java.util.Scanner;
import java.util.Random;

public class mastermind {
    public static void main(String[] args) {
        String difficulte="";
        Scanner clavier =new Scanner(System.in);
        Random random = new Random();
        int[] sequence = new int[6];
        while (!difficulte.equals("facile") && !difficulte.equals("normal") && !difficulte.equals("difficile") && !difficulte.equals("extreme")) {
            System.out.println("Choisir la difficulté (facile, normal, difficile, extreme) : ");
            difficulte = clavier.nextLine();
        }
        if (difficulte.equals("facile")) {
            sequence[0] = random.nextInt(9)+1;
            sequence[1] = random.nextInt(9)+1;
            while (sequence[1] == sequence[0]) {
                sequence[1] = random.nextInt(9)+1;
            }
            sequence[2] = random.nextInt(9)+1;
            while (sequence[2] == sequence[0] || sequence[2] == sequence[1]) {
                sequence[2] = random.nextInt(9)+1;
            }
            sequence[3] = random.nextInt(9)+1;
            while (sequence[3] == sequence[0] || sequence[3] == sequence[1] || sequence[3] == sequence[2]) {
                sequence[3] = random.nextInt(9)+1;
            }
            sequence[4] = random.nextInt(9)+1;
            while (sequence[4] == sequence[0] || sequence[4] == sequence[1] || sequence[4] == sequence[2] || sequence[4] == sequence[3]) {
                sequence[4] = random.nextInt(9)+1;
            }
            sequence[5] = random.nextInt(9)+1;
            while (sequence[5] == sequence[0] || sequence[5] == sequence[1] || sequence[5] == sequence[2] || sequence[5] == sequence[3] || sequence[5] == sequence[4]) {
                sequence[5] = random.nextInt(9)+1;
            }
            String affichage = "";
            for (int i = 0; i < sequence.length; i++) {
                affichage = affichage + sequence[i];
            }

            System.out.println(affichage);
            int proposition = 15;
            boolean flag = false;
            while (!flag) {

            int prop = 0;
            boolean saisieValide = false;
            while (!saisieValide) {
                System.out.println("Faites une proposition : ");
                if (clavier.hasNextInt()) {
                    prop = clavier.nextInt();
                    if (prop<100000 || prop > 999999) {
                        System.out.println("Nombre invalide, il yen a 6 a saisir");
                    } else {
                        saisieValide = true;
                    }
                } else {
                    System.out.println("Type invalide");
                    clavier.next();
                }

            }

            clavier.skip("\n");
            System.out.println(prop);
            String propString = Integer.toString(prop);
            String[] propTab;
            propTab = propString.split("");
            String resultat = "";
            String chiffre = "";
            String[] fait = {"3", "3", "3", "3", "3", "3"};
            for (int i = 0; i < propTab.length; i++) {
                if (Integer.valueOf(propTab[i]) == sequence[i]) {
                    chiffre = "2";
                    fait[i] = chiffre;
                }
            }
            for (int i = 0; i < propTab.length; i++) {
                for (int j = 0; j < propTab.length; j++) {
                    if (Integer.valueOf(propTab[j]) == sequence[i] && j != i && (fait[j].equals("3"))) {
                        chiffre = "1";
                        fait[j] = chiffre;
                        j=propTab.length;
                    }
                }
            }
            for (int i = 0; i < propTab.length; i++) {
                if (fait[i].equals("3")) {
                    fait[i] = "0";
                }
            }
            proposition--;
            String resultatFinal = "";
            for (int i = 0; i < propTab.length; i++) {
            resultatFinal = resultatFinal+fait[i];}
                System.out.println(resultatFinal);
            if (proposition == 0 || resultatFinal.equals("222222")) {
                System.out.println("Bravo !");
                flag = true;
            }else{
                System.out.println("Plus que "+proposition+" proposition(s)...");
                flag = false;
            }


        }
        } else if(difficulte.equals("normal")) {
            sequence[0] = random.nextInt(9)+1;
            sequence[1] = random.nextInt(9)+1;
            sequence[2] = random.nextInt(9)+1;
            sequence[3] = random.nextInt(9)+1;
            sequence[4] = random.nextInt(9)+1;
            sequence[5] = random.nextInt(9)+1;
            String affichage = "";
            for (int i = 0; i < sequence.length; i++) {
                affichage = affichage + sequence[i];
            }
            System.out.println(affichage);
            int proposition = 15;
            boolean flag = false;
            while (!flag) {

                int prop = 0;
                boolean saisieValide = false;
                while (!saisieValide) {
                    System.out.println("Faites une proposition : ");
                    if (clavier.hasNextInt()) {
                        prop = clavier.nextInt();
                        if (prop<100000 || prop > 999999) {
                            System.out.println("Nombre invalide, il yen a 6 a saisir");
                        } else {
                            saisieValide = true;
                        }
                    } else {
                        System.out.println("Type invalide");
                        clavier.next();
                    }

                }

                clavier.skip("\n");
                System.out.println(prop);
                String propString = Integer.toString(prop);
                String[] propTab;
                propTab = propString.split("");
                String resultat = "";
                String chiffre = "";
                String[] fait = {"3", "3", "3", "3", "3", "3"};
                for (int i = 0; i < propTab.length; i++) {
                    if (Integer.valueOf(propTab[i]) == sequence[i]) {
                        chiffre = "2";
                        fait[i] = chiffre;
                    }
                }
                for (int i = 0; i < propTab.length; i++) {
                    System.out.print(fait[i]);
                }
                System.out.print(" ");
                for (int i = 0; i < propTab.length; i++) {
                    for (int j = 0; j < propTab.length; j++) {
                        if (Integer.valueOf(propTab[i]) == sequence[j] && j != i && (fait[j].equals("3"))) {
                            chiffre = "1";
                            fait[j] = chiffre;
                        }
                    }
                }
                for (int i = 0; i < propTab.length; i++) {
                    if (fait[i].equals("3")) {
                        fait[i] = "0";
                    }
                }
                proposition--;
                String resultatFinal = "";
                for (int i = 0; i < propTab.length; i++) {
                    resultatFinal = resultatFinal+fait[i];}
                System.out.println(resultatFinal);
                if (proposition == 0 || resultatFinal.equals("222222")) {
                    System.out.println("Bravo !");
                    flag = true;
                }else{
                    System.out.println("Plus que "+proposition+" proposition(s)...");
                    flag = false;
                }


            }
        }
    }
}
