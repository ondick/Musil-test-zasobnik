public class Misto {
    private String nazev;
    private String kontinent;
    private int pobytVeDnech;

    public Misto(String nazev, String kontinent, int pobytVeDnech) {
        this.nazev = nazev;
        this.kontinent = kontinent;
        this.pobytVeDnech = pobytVeDnech;
    }

    public String getNazev() {
        return nazev;
    }

    public void setNazev(String nazev) {
        this.nazev = nazev;
    }

    public String getKontinent() {
        return kontinent;
    }

    public void setKontinent(String kontinent) {
        this.kontinent = kontinent;
    }

    public int getPobytVeDnech() {
        return pobytVeDnech;
    }

    public void setPobytVeDnech(int pobytVeDnech) {
        this.pobytVeDnech = pobytVeDnech;
    }

    @Override
    public String toString() {
        return "Misto{" +
                "nazev='" + nazev + '\'' +
                ", kontinent='" + kontinent + '\'' +
                ", pobytVeDnech=" + pobytVeDnech +
                '}';
    }
    public String naRadek(){
        return nazev+"; "+kontinent+"; "+pobytVeDnech;
    }
}
