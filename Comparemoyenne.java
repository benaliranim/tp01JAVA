import java.util.Comparator;

public class Comparemoyenne implements Comparator<Etudiant> {

    @Override
    public int compare(Etudiant e1, Etudiant e2) {
        return Float.compare(e1.calculMoyenne(), e2.calculMoyenne());
    }
}
