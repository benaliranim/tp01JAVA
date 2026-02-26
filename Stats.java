import java.util.List;

public class Stats<T extends Statisticable> {

    private List<T> liste;

    public Stats(List<T> liste) {
        this.liste = liste;
    }

    public float moyenne() {
        float somme = 0;
        for (T element : liste) {
            somme += element.getValue();
        }
        return somme / liste.size();
    }

    public T maximum() {
        T max = liste.get(0);

        for (T element : liste) {
            if (element.getValue() > max.getValue()) {
                max = element;
            }
        }
        return max;
    }

    public T minimum() {
        T min = liste.get(0);

        for (T element : liste) {
            if (element.getValue() < min.getValue()) {
                min = element;
            }
        }
        return min;
    }
}