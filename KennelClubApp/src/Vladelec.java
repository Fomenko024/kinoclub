public class Vladelec {
    private int idVladelca;
    private String fam;
    private String name;
    private String otchestvo;
    private String telefon;

    public Vladelec(int idVladelca, String fam, String name, String otchestvo, String telefon) {
        this.idVladelca = idVladelca;
        this.fam = fam;
        this.name = name;
        this.otchestvo = otchestvo;
        this.telefon = telefon;
    }

    public int getIdVladelca() { return idVladelca; }
    public String getFam() { return fam; }
    public String getName() { return name; }
    public String getOtchestvo() { return otchestvo; }
    public String getTelefon() { return telefon; }
}
