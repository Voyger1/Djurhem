
public class Katt extends Djur {

    public Katt(String namn, double vikt) {
        super(namn, vikt);
    }

    @Override
    public void lat() {
        System.out.println("Katten jamar");
    }
}