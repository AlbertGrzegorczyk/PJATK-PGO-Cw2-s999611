public class Biblioteka {
    private Ksiazka[] ksiazki;
    private int liczbaKsiazek;

    public Biblioteka(int wielkosc) {
        ksiazki = new Ksiazka[wielkosc];
        liczbaKsiazek = 0;
    }
    public void dodajKsiazke(Ksiazka ksiazka) {
        if(liczbaKsiazek < ksiazki.length) {
            ksiazki[liczbaKsiazek++] = ksiazka;
        } else {
            System.out.println("Za mala pojemnosc biblioteki");
        }
    }

    public void setKsiazki(Ksiazka[] ksiazki) {
        this.ksiazki = ksiazki;
    }

    public Ksiazka[] getKsiazki() {
        return ksiazki;
    }

    public int getLiczbaKsiazek() {
        return liczbaKsiazek;
    }

    public void setLiczbaKsiazek(int liczbaKsiazek) {
        this.liczbaKsiazek = liczbaKsiazek;
    }

    public void wypiszDostepneKsiazki(){
        for(int i = 0; i < liczbaKsiazek; i++) {
        Ksiazka ksiazka = ksiazki[i];
        if(ksiazka.getCzyDostepna()) {
            ksiazka.wypiszInfo();
        }
        }
    }
    public Ksiazka pobierzKsiazkePoTytule(String tytul) {
        for(int i = 0; i < liczbaKsiazek; i++) {
            Ksiazka ksiazka = ksiazki[i];
            if(ksiazka.getTytul().equalsIgnoreCase(tytul)) {
                return ksiazka;
            }
        }
        return null;
    }
    public int zwrocLiczbeDostepnychKsiazek(){
        int liczbaDostepnychKsiazek = 0;
        for(int i = 0; i < liczbaKsiazek; i++) {
            Ksiazka ksiazka = ksiazki[i];
            if(ksiazka.getCzyDostepna()){
                liczbaDostepnychKsiazek++;
            }
        }
        return liczbaDostepnychKsiazek;
    }
}
