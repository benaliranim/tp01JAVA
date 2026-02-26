import java.util.ArrayList;

public class Etudiant implements Statisticable, Comparable<Etudiant> {

    private String matricule;
    private String nom;
    private ArrayList<Note> notes;

    public Etudiant(String matricule, String nom) {
        this.matricule = matricule;
        this.nom = nom;
        this.notes = new ArrayList<>();
    }

    public void addNote(Note n) {
        notes.add(n);
    }

    public String getNom() {
        return nom;
    }

    public String getMatricule() {
        return matricule;
    }

    public ArrayList<Note> getNotes() {
        return notes;
    }
    public float calculMoyenne() {
        float somme = 0;
        for (Note n : notes) {
            somme += n.getValeur();
        }
        if (notes.size() == 0)
            return 0;
        return somme / notes.size();
    }
    @Override
    public float getValue() {
        return calculMoyenne();
    }

    @Override
    public String toString() {
        return matricule + " - " + nom + " - Moyenne: " + calculMoyenne();
    }
    @Override
    public int compareTo(Etudiant e) {
        return this.matricule.compareTo(e.matricule);
    }
}