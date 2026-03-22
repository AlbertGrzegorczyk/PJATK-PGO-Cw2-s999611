public class Czytelnik {
    private String imie;
    private String nazwisko;
    private String nrKarty;
    private int liczbaWypozyczen;

    public Czytelnik(
            String imie,
            String nazwisko,
            String nrKarty,
            int liczbaWypozyczen
    ) {
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.nrKarty = nrKarty;
        this.liczbaWypozyczen = liczbaWypozyczen;
    }

    public void setImie(String imie) {
        this.imie = imie;
    }

    public void setNazwisko(String nazwisko) {
        this.nazwisko = nazwisko;
    }

    public void setNrKarty(String nrKarty) {
        this.nrKarty = nrKarty;
    }

    public void setLiczbaWypozyczen(int liczbaWypozyczen) {
        this.liczbaWypozyczen = liczbaWypozyczen;
    }

    public String getImie() {
        return imie;
    }

    public String getNazwisko() {
        return nazwisko;
    }

    public String getNrKarty() {
        return nrKarty;
    }

    public int getLiczbaWypozyczen() {
        return liczbaWypozyczen;
    }

    public void wypiszDane(){
        System.out.printf("Imie: %s, Nazwisko: %s, Nr karty: %s, Liczba wypożyczeń: %s",
        imie,
        nazwisko,
        nrKarty,
        liczbaWypozyczen);

    }

    public void zwiekszLiczbeWypozyczen() {
        liczbaWypozyczen++;
    }

    public void zmiejszLiczbeWypozyczen() {
        if(liczbaWypozyczen <= 0){
            return;
        }
        liczbaWypozyczen--;
    }
}

