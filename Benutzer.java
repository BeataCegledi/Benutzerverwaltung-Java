package Tag07.Aufgaben;

public class Benutzer {
    private String benutzername; // wenn ich final dazuschreiben hätte könnte ich es nicht mehr ändern
    private String email;
    private String passwort;
    private boolean aktiv;

    private static int anzahl = 0;

    // Hauptkonstruktor: Name, Email, Passwort mit aktiv=true
    public Benutzer(String benutzername, String email, String passwort) {
        this(benutzername, email, passwort, true);
    }

    // Überladener Konstruktor: Name, Email, Passwort, Aktiv-Status
    public Benutzer(String benutzername, String email, String passwort, boolean aktiv) {
        this.benutzername = benutzername;
        this.email = email;
        this.passwort = passwort;
        this.aktiv = aktiv;
        anzahl++;
    }

    // Methode zur Ausgabe der Benutzerinformationen
    public void anzeigen() {
        IO.println("Benutzername: " + this.benutzername);
        IO.println("Email: " + this.email);
        IO.println("Passwort: " + this.passwort);
        IO.println("Ist aktiv? " + this.aktiv + "\n");
    }

    // Aufgabe 03-Methoden
    public void info(){
        IO.println("Benutzername: " + this.benutzername);
        IO.println("Email: " + this.email);

        IO.println("Ist aktiv? " + this.aktiv);
    }

    public boolean passwortPruefen(String eingabe){
        return this.passwort.equals(eingabe);
    }

    // Getter-Setter Aufgabe
    public String getBenutzername() {
        return this.benutzername;
    }

    public String getEmail() {
        return this.email;
    }

    public String getPasswort() {
        return this.passwort;
    }

    public boolean isAktiv() {
        return this.aktiv;
    }


    public void setEmail(String email) {
        this.email = email;
    }

    public void setPasswort(String passwort) {
        this.passwort = passwort;
    }

    public void setBenutzername(String benutzername) {this.benutzername = benutzername;}

    public static int getAnzahl() {return anzahl;}

    public static void benutzerGeloescht() {anzahl--;}

    public void deaktivieren(){
        this.aktiv = false;
    }

    public void aktivieren(){
        this.aktiv = true;
    }


}

