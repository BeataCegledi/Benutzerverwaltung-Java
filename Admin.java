package Tag07.Aufgaben;

public class Admin extends Benutzer {
    private boolean superAdmin;

    public Admin(String benutzername, String email, String passwort) {
        super(benutzername, email, passwort);
        this.superAdmin = false;
    }

    public Admin(String benutzername, String email, String passwort, boolean aktiv, boolean superAdmin) {
        super(benutzername, email, passwort, aktiv);
        this.superAdmin = superAdmin;
    }

    public boolean isSuperAdmin() {
        return superAdmin;
    }
    @Override
    public void info() {
        super.info();
        IO.println("Ist Admin? " + this.isSuperAdmin());
    }
}
