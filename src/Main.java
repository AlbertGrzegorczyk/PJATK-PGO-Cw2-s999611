public class Main {
    public static void main(String[] args) {
        Ksiazka ksiazka1 = new Ksiazka("harry potter", "Ja", 150, true );
        Ksiazka ksiazka2 = new Ksiazka("harry potter", "Ja", 150, true );
        Ksiazka ksiazka3 = new Ksiazka("harry potter", "Ja", 150, true );
        Ksiazka ksiazka4 = new Ksiazka("harry potter", "Ja", 150, true );

        ksiazka1.wypiszInfo();
        ksiazka2.wypozycz();
        ksiazka1.wypiszInfo();
        ksiazka1.zwroc();
        ksiazka1.wypiszInfo();

    }

}
