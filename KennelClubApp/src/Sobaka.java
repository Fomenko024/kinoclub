public class Sobaka {
    private int idSobaki;
    private String klichka;
    private String poroda;
    private String vladelec;
    private String nomerKlejma;
    private String dataRozhdeniya;
    private String pol;

    public Sobaka(int idSobaki, String klichka, String poroda, String vladelec, String nomerKlejma, String dataRozhdeniya, String pol) {
        this.idSobaki = idSobaki;
        this.klichka = klichka;
        this.poroda = poroda;
        this.vladelec = vladelec;
        this.nomerKlejma = nomerKlejma;
        this.dataRozhdeniya = dataRozhdeniya;
        this.pol = pol;
    }

    public int getIdSobaki() { return idSobaki; }
    public String getKlichka() { return klichka; }
    public String getPoroda() { return poroda; }
    public String getVladelec() { return vladelec; }
    public String getNomerKlejma() { return nomerKlejma; }
    public String getDataRozhdeniya() { return dataRozhdeniya; }
    public String getPol() { return pol; }
}
