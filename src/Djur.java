
public abstract class Djur {

    private final String namn;
    private double vikt;

    private static int antalDjur = 0;
    private static final double MIN_VIKT = 0.1;

    public Djur(String namn, double vikt) {
        this.namn = namn;

        if (vikt >= MIN_VIKT) {
            this.vikt = vikt;
            antalDjur++;
        } else {
            throw new IllegalArgumentException("Vikten måste vara minst 0.1!");
        }
    }

    public String getNamn() {
        return namn;
    }

    public double getVikt() {
        return vikt;
    }

    public void setVikt(double vikt) {
        if (vikt >= MIN_VIKT) {
            this.vikt = vikt;
        } else {
            System.out.println("Vikten måste vara minst 0.1!");
        }
    }

    public static int getAntalDjur() {
        return antalDjur;
    }

    public abstract void lat();
}
