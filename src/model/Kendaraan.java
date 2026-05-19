package model;

public class Kendaraan {
    private int id;
    private String platNomor, jenis, merk;

    public Kendaraan(int id, String platNomor, String jenis, String merk) {
        this.id = id;
        this.platNomor = platNomor;
        this.jenis = jenis;
        this.merk = merk;
    }

    public int getId() { return id; }
    public String getPlatNomor() { return platNomor; }
    public String getJenis() { return jenis; }
    public String getMerk() { return merk; }
}