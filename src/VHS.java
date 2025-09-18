public class VHS extends Medium {
    private int Spieldauer;
    private String Filmqualitaet;

    public VHS(String titel, int wert, String standort, int spieldauer, String filmqualitaet) {
        super(titel, wert, standort);
        this.Spieldauer = spieldauer;
        this.Filmqualitaet = filmqualitaet;
    }

    public String getFilmqualitaet() {
        return Filmqualitaet;
    }

    public void setFilmqualitaet(String filmqualitaet) {
        Filmqualitaet = filmqualitaet;
    }

    public int getSpieldauer() {
        return Spieldauer;
    }

    public void setSpieldauer(int spieldauer) {
        Spieldauer = spieldauer;
    }
}
