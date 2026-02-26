public class Note implements Statisticable {

    private String cours;
    private float valeur;

    public Note(String cours, float valeur) {
        this.cours = cours;
        this.valeur = valeur;
    }

    public String getCours() {
        return cours;
    }

    public float getValeur() {
        return valeur;
    }

    // Pour les statistiques
    @Override
    public float getValue() {
        return valeur;
    }

    @Override
    public String toString() {
        return cours + " : " + valeur;
    }
}