
public class Hund extends Djur {

    public Hund(String namn, double vikt) {
        super(namn, vikt);
    }

    @Override
    public void lat() {
        System.out.println("Hunden skäller");
    }
}
