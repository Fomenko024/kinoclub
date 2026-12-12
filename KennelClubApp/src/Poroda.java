public class Poroda {
    private int idPorody;
    private String nazvanie;
    private String gruppa;
    private String strana;

    public Poroda(int idPorody, String nazvanie, String gruppa, String strana) {
        this.idPorody = idPorody;
        this.nazvanie = nazvanie;
        this.gruppa = gruppa;
        this.strana = strana;
    }

    public int getIdPorody() { return idPorody; }
    public String getNazvanie() { return nazvanie; }
    public String getGruppa() { return gruppa; }
    public String getStrana() { return strana; }
}
