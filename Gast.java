package Tag07.Aufgaben;

public class Gast extends Benutzer {
    private int gueltigBis;

    public Gast(String benutzername, String email, String passwort) {
        super(benutzername, email, passwort);
        this.gueltigBis = 0;
    }

    public Gast(String benutzername, String email,  String passwort, boolean aktiv, int gueltigBis) {
        super(benutzername, email, passwort, aktiv);
        this.gueltigBis = gueltigBis;
    }

    public boolean getIsAktiv() {
        return super.isAktiv();
    }

    public int getGueltigBis() {
        return gueltigBis;
    }

    @Override
    public void info() {
        IO.println("Benutzername Gast: " + super.getBenutzername() + "_guest, gültig bis " + this.getGueltigBis() + " Tage.");
        IO.println("\nIst aktiv? " + this.getIsAktiv());
    }
}
