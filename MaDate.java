import java.util.Scanner;

public class MaDate {
    private int jour;
    private int mois;
    private int annee;

    public MaDate(int jour, int mois, int annee) {
        setJour(jour);
        setMois(mois);
        setAnnee(annee);
    }

    public MaDate(int annee) {
        this.jour = 1;
        this.mois = 1;
        this.annee = annee;
    }

    public int getJour() {
        return jour;
    }

    public int getMois() {
        return mois;
    }

    public int getAnnee() {
        return annee;
    }

    public void setJour(int j) {
        if (j >= 1 && j <= 31)
            this.jour = j;
        else
            System.out.println("Jour invalide !");
    }

    public void setMois(int m) {
        if (m >= 1 && m <= 12)
            this.mois = m;
        else
            System.out.println("Mois invalide !");
    }

    public void setAnnee(int a) {
        if (a > 0)
            this.annee = a;
        else
            System.out.println("Année invalide !");
    }

    public String toString() {
        return jour + "/" + mois + "/" + annee;
    }

    private boolean estBissextile() {
        return (annee % 4 == 0 && annee % 100 != 0) || (annee % 400 == 0);
    }

    private int joursDansMois(int mois) {
        switch (mois) {
            case 2:
                return estBissextile() ? 29 : 28;
            case 4:
            case 6:
            case 9:
            case 11:
                return 30;
            default:
                return 31;
        }
    }

    public void ajouterUnJour() {
        jour++;
        if (jour > joursDansMois(mois)) {
            jour = 1;
            mois++;
            if (mois > 12) {
                mois = 1;
                annee++;
            }
        }
    }

    public void ajouterPlusieursJours(int n) {
        for (int i = 0; i < n; i++) {
            ajouterUnJour();
        }
    }

    public void ajouterUnMois() {
        mois++;
        if (mois > 12) {
            mois = 1;
            annee++;
        }
        if (jour > joursDansMois(mois)) {
            jour = joursDansMois(mois);
        }
    }

    public void ajouterUnAn() {
        annee++;
        if (mois == 2 && jour == 29 && !estBissextile()) {
            jour = 28;
        }
    }

    public static void main(String[] args) {

        MaDate date1 = new MaDate(31, 12, 2023);
        MaDate date2 = new MaDate(28, 2, 2024);
        MaDate date3 = new MaDate(2020);

        date1.setJour(15);
        date2.setMois(3);
        System.out.println("Date 1 : " + date1);
        System.out.println("Date 2 : " + date2);
        System.out.println("Date 3 : " + date3);

        System.out.println("\nChoisissez une date à modifier (1, 2 ou 3) :");
        int choixDate = sc.nextInt();
        MaDate dateChoisie = (choixDate == 1) ? date1 : (choixDate == 2) ? date2 : date3;

        System.out.println("Date choisie : " + dateChoisie);
        System.out.println("Que voulez-vous faire ?");
        System.out.println("1 - Ajouter un jour");
        System.out.println("2 - Ajouter plusieurs jours");
        System.out.println("3 - Ajouter un mois");
        System.out.println("4 - Ajouter une année");
        int choix = sc.nextInt();

        switch (choix) {
            case 1:
                dateChoisie.ajouterUnJour();
                break;
            case 2:
                System.out.print("Combien de jours à ajouter ? ");
                int n = sc.nextInt();
                dateChoisie.ajouterPlusieursJours(n);
                break;
            case 3:
                dateChoisie.ajouterUnMois();
                break;
            case 4:
                dateChoisie.ajouterUnAn();
                break;
            default:
                System.out.println("Choix invalide.");
        }

        System.out.println("Nouvelle date : " + dateChoisie);
        sc.close();
    }
}
