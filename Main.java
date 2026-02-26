import java.util.*;

public class Main {
    public static void main(String[] args) {

        Etudiant e1 = new Etudiant("1", "Ali");
        e1.addNote(new Note("Math", 15));
        e1.addNote(new Note("Java", 18));

        Etudiant e2 = new Etudiant("2", "Sana");
        e2.addNote(new Note("Math", 10));
        e2.addNote(new Note("Java", 12));

        ArrayList<Etudiant> liste = new ArrayList<>();
        liste.add(e1);
        liste.add(e2);

        Collections.sort(liste);
        System.out.println("Tri par matricule:");
        System.out.println(liste);

        Collections.sort(liste, new Comparemoyenne());
        System.out.println("Tri par moyenne:");
        System.out.println(liste);

        Stats<Etudiant> stats = new Stats<>(liste);
        System.out.println("Moyenne groupe: " + stats.moyenne());
        System.out.println("Meilleur étudiant: " + stats.maximum());
        System.out.println("Moins bon étudiant: " + stats.minimum());
    }
}