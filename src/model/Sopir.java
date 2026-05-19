package model;

public class Sopir {
    private int id;
    private String nama, noSim, noHp;

    public Sopir(int id, String nama, String noSim, String noHp) {
        this.id = id;
        this.nama = nama;
        this.noSim = noSim;
        this.noHp = noHp;
    }

    public int getId() { return id; }
    public String getNama() { return nama; }
    public String getNoSim() { return noSim; }
    public String getNoHp() { return noHp; }
}