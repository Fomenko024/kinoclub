public class Trener {
    private int idTrenera;
    private String fam;
    private String name;
    private String specializaciya;

    public Trener(int idTrenera, String fam, String name, String specializaciya) {
        this.idTrenera = idTrenera;
        this.fam = fam;
        this.name = name;
        this.specializaciya = specializaciya;
    }

    public int getIdTrenera() { return idTrenera; }
    public String getFam() { return fam; }
    public String getName() { return name; }
    public String getSpecializaciya() { return specializaciya; }
}
