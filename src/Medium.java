public class Medium {
    String Titel;
    int Wert;
    String Standort;

    public Medium(String titel, int wert, String standort) {
        this.Titel = titel;
        this.Wert = wert;
       this.Standort = standort;
    }



    public String getTitel() {
        return Titel;
    }

    public void setTitel(String titel) {
        Titel = titel;
    }

    public int getWert() {
        return Wert;
    }

    public void setWert(int wert) {
        Wert = wert;
    }

    public String getStandort() {
        return Standort;
    }

    public void setStandort(String standort) {
        Standort = standort;
    }
}
