public class Ksiazka {
    private String tytul;
    private String autor;
    private int liczbaStron;
    private boolean czyDostepna;

    public Ksiazka(String tytul, String autor, int liczbaStron,  boolean czyDostepna) {
        this.tytul = tytul;
        this.autor = autor;
        this.liczbaStron = liczbaStron;
        this.czyDostepna = czyDostepna;

    }
    public String getTytul() {
        return tytul;
    }

    public String getAutor() {
        return autor;
    }
    public int getLiczbaStron() {
        return liczbaStron;
    }
    public boolean getCzyDostepna() {
        return czyDostepna;
    }
    public void wypiszInfo() {
        System.out.println("Tytul: " + tytul + ", Autor: " + autor + ", LiczbaStron: " + liczbaStron + ", czyDostępna: " + czyDostepna);
    }

    public void wypozycz() {
        czyDostepna = false;
    }

    public void zwroc() {
        czyDostepna = true;
    }

    public void setTytul(String tytul) {
        this.tytul = tytul;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setLiczbaStron(int liczbaStron) {
        this.liczbaStron = liczbaStron;
    }

    public void setCzyDostepna(boolean czyDostepna) {
        this.czyDostepna = czyDostepna;
    }
}
