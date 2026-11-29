
public class Main {

    public static void main(String[] args) {

        Hund hund = new Hund("Bosse", 12.5);
        Katt katt = new Katt("Misse", 4.2);

        Djur[] djurLista = {hund, katt};

        for (Djur djur : djurLista) {
            visaDjur(djur);
        }

        hund.setVikt(0);

        System.out.println("Kan inte sätta vikten till 0 kg.");
        System.out.println("Vikten är fortfarande " + hund.getVikt() + " kg.");

        System.out.println("Antal djur på hemmet: " + Djur.getAntalDjur());
    }

    public static void visaDjur(Djur djur) {
        System.out.print(djur.getNamn() + ": ");
        djur.lat();
        System.out.println("Vikt: " + djur.getVikt() + " kg");
        System.out.println();
    }
}
