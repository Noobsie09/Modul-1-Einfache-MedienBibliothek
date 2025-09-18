public class Cartdrige extends Medium{
   private boolean vollstaendigesSet;
   private String Entwicklerstudio;
   private String Konsolentyp;

    public Cartdrige(String titel, int wert, String standort, boolean vollstaendigesSet, String entwicklerstudio, String konsolentyp) {
        super(titel, wert, standort);
        this.vollstaendigesSet = vollstaendigesSet;
        this.Entwicklerstudio = entwicklerstudio;
        this.Konsolentyp = konsolentyp;
    }

    public boolean isVollstaendigesSet() {
        return vollstaendigesSet;
    }

    public void setVollstaendigesSet(boolean vollstaendigesSet) {
        this.vollstaendigesSet = vollstaendigesSet;
    }

    public String getEntwicklerstudio() {
        return Entwicklerstudio;
    }

    public void setEntwicklerstudio(String entwicklerstudio) {
        Entwicklerstudio = entwicklerstudio;
    }

    public String getKonsolentyp() {
        return Konsolentyp;
    }

    public void setKonsolentyp(String konsolentyp) {
        Konsolentyp = konsolentyp;
    }
}
