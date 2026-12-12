public class Zanyatie {
    private int idZanyatiya;
    private String dataZanyatiya;
    private String sobaka;
    private String trener;
    private String tip;
    private String stoimost;

    public Zanyatie(int idZanyatiya, String dataZanyatiya, String sobaka, String trener, String tip, String stoimost) {
        this.idZanyatiya = idZanyatiya;
        this.dataZanyatiya = dataZanyatiya;
        this.sobaka = sobaka;
        this.trener = trener;
        this.tip = tip;
        this.stoimost = stoimost;
    }

    public int getIdZanyatiya() { return idZanyatiya; }
    public String getDataZanyatiya() { return dataZanyatiya; }
    public String getSobaka() { return sobaka; }
    public String getTrener() { return trener; }
    public String getTip() { return tip; }
    public String getStoimost() { return stoimost; }
}
