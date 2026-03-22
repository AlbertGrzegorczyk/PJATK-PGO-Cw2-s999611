public class Main {
    public static void main(String[] args) {
        Ksiazka ksiazka1 = new Ksiazka("harry potter", "Ja", 150, true );
        Ksiazka ksiazka2 = new Ksiazka("harry potter", "Ja", 150, true );
        Ksiazka ksiazka3 = new Ksiazka("harry potter", "Ja", 150, true );
        Ksiazka ksiazka4 = new Ksiazka("harry potter", "Ja", 150, true );

        ksiazka1.wypiszInfo();
        ksiazka1.wypozycz();
        ksiazka1.wypiszInfo();
        ksiazka1.zwroc();
        ksiazka1.wypiszInfo();

        System.out.println();

        Czytelnik czytelnik1 = new Czytelnik("Kacper", "Kowalski", "12341231", 2);
        czytelnik1.wypiszDane();
        czytelnik1.zmiejszLiczbeWypozyczen();
        czytelnik1.wypiszDane();
        czytelnik1.zwiekszLiczbeWypozyczen();
        czytelnik1.wypiszDane();
        czytelnik1.zmiejszLiczbeWypozyczen();
        czytelnik1.wypiszDane();


        Biblioteka biblioteka = new Biblioteka(1);
        biblioteka.dodajKsiazke(ksiazka1);
    }
}
