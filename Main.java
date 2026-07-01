package Tag07.Aufgaben;


import java.util.ArrayList;
import java.util.Scanner;




public class Main {
    private static void writeMenu() {
        IO.println("=============== Benutzerverwaltung ===============");
        IO.println(" 1) Benutzerliste anzeigen");
        IO.println(" 2) Benutzer hinzufügen");
        IO.println(" 3) Benutzer löschen");
        IO.println(" 4) Benutzer suchen");
        IO.println(" 5) Benutzer bearbeiten ");
        IO.println(" 6) Spezialfunktionen: Benutzer-Anzahl anzeigen");
        IO.println(" 0) Programm beenden");
        IO.println(" -------------------------------------------------");
        IO.println("      Auswahl:");
    }


    static void main(){
        Benutzer tim = new Benutzer("Tim", "tim@test.de", "Tim123");
        Benutzer anna = new Benutzer("Anna", "anna@test.de", "Anna123");
        Benutzer max = new Benutzer("Max", "max@test.de", "Max123", false);
        Admin lisa = new Admin("Lisa", "lisa@adminmail.com", "Admin123", true, true);
        Gast greta = new Gast("Greta", "greta@gast.de", "Greta123", true, 15);


        IO.println("********** Aufgabe Benutzerverwaltung **********");
        ArrayList<Benutzer> liste = new ArrayList<>();
        liste.add(tim);
        liste.add(anna);
        liste.add(max);
        liste.add(lisa);
        liste.add(greta);

        Scanner input = new Scanner(System.in);
        while (true) {
            writeMenu();
            boolean gefunden = false;
            int menu = input.nextInt();
            if ((menu < 0) || (menu > 6)) {
                IO.println("Ungültige Eingabe!");
                continue;
            }
            switch (menu) {
                    case 0:
                        IO.println("Auf Wiedersehen!");
                        System.exit(0);
                        break;
                    case 1:
                        IO.println("Die aktuelle Benutzerliste: \n");
                        for (Benutzer benutzer : liste) {
                            benutzer.info();
                            IO.println("\n ======================================== \n");
                        }
                        break;
                    case 2:
                        int typ;
                        do {
                            IO.println("Welchen Benutzertyp möchtest du hinzufügen? ");
                            IO.println(" 1) Benutzer");
                            IO.println(" 2) Admin");
                            IO.println(" 3) Gast");
                            IO.println(" -------------------------------------------------");
                            IO.println("      Auswahl:");
                            typ = input.nextInt();
                        } while ((typ > 3) || (typ < 1));

                        String name = IO.readln("Benutzername: ");
                        String email =  IO.readln("Email: ");
                        String passwort = IO.readln("Passwort: ");
                        boolean aktiv = true;
                        switch (typ) {
                            case 1:
                                liste.add(new Benutzer(name, email, passwort, aktiv));
                                break;
                            case 2:
                                String superA ="";
                                while (!superA.equalsIgnoreCase("j") && !superA.equalsIgnoreCase("n")) {
                                    superA = IO.readln("Ist er SuperAdmin (j/n)?");
                                }
                                liste.add(new Admin(name, email, passwort, aktiv,(superA.equalsIgnoreCase( "j"))));
                                break;
                            case 3:
                                IO.println("Für wie viele Tage ist es gültig? ");
                                int gueltig = input.nextInt();
                                liste.add(new Gast(name, email, passwort, aktiv, gueltig));
                                break;
                        }
                        IO.println("Die folgende Benutzer wurde hinzugefügt: ");
                        liste.getLast().info();
                        IO.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");
                        break;
                    case 3:
                        String loeschen = IO.readln("Gib mir bitte die Email-Adresse von den Benutzer den du löschen möchtest: ");
                        for  (Benutzer benutzer : liste) {
                            if (benutzer.getEmail().equalsIgnoreCase(loeschen)) {
                                liste.remove(benutzer);
                                Benutzer.benutzerGeloescht();
                                gefunden =  true;
                                IO.println(" Benutzer " + benutzer.getBenutzername() + " wurde erfolgreich gelöscht!");
                                break;
                            };
                        }
                    if (!gefunden) {IO.println("Fehler! Benutzer ist nicht in unsere Liste! ");}
                    break;
                    case 4:
                        String suche = IO.readln("Gib mir bitte die Email-Adresse von den Benutzer den du suchst: ");
                        for  (Benutzer benutzer : liste) {
                            if (benutzer.getEmail().equalsIgnoreCase(suche)) {
                                IO.println("Benutzer " + benutzer.getBenutzername() + " gefunden: ");
                                benutzer.info();
                                gefunden =  true;
                                break;
                            };
                        }
                        if (!gefunden) {IO.println("Fehler! Benutzer ist nicht in unsere Liste! ");}
                        break;
                    case 5:
                        String aendern = IO.readln("Gib mir bitte die Email-Adresse von den Benutzer den du bearbeiten möchtest: ");
                        for  (Benutzer benutzer : liste) {
                            if (benutzer.getEmail().equalsIgnoreCase(aendern)) {
                                IO.println("Benutzer gefunden: ");
                                benutzer.info();
                                gefunden =  true;
                                IO.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");
                                while (true) {
                                    IO.println("Benutzer bearbeiten:");
                                    IO.println(" 1) Name ändern");
                                    IO.println(" 2) E-Mail ändern");
                                    IO.println(" 3) Passwort ändern");
                                    IO.println(" 0) Abbrechen");
                                    IO.println(" ----------------------------------------------");
                                    IO.println(" Dein Auswahl: ");
                                    int untermenu = input.nextInt();

                                    switch (untermenu) {
                                        case 0:
                                            benutzer.info();
                                            IO.println();
                                            break;
                                        case 1:
                                            benutzer.setBenutzername(IO.readln("Gib die neuer Name ein: "));
                                            break;
                                        case 2:
                                            benutzer.setEmail(IO.readln("Gib die neue E-Mail ein: "));
                                            break;
                                        case 3:
                                            benutzer.setPasswort(IO.readln("Gib die neues Passwort ein: "));
                                            break;
                                    }
                                    if (untermenu == 0) break;
                                }
                            };
                        }
                        if (!gefunden) {IO.println("Fehler! Benutzer ist nicht in unsere Liste! \n");}
                        break;
                    case 6:
                        IO.println("Anzahl den Benutzer in unsere Liste: " + Benutzer.getAnzahl());
                        IO.println("\n~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ \n");
                        break;
                    default:
                        IO.println("Bitte eine Zahl zwischen 0 und 6 eingeben!");
                }
        }
    }
}
