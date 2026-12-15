
public abstract class Pegawai {

    private String nama;
    private String idPegawai;
    private String posisi;

    public Pegawai(String nama, String idPegawai, String posisi) {
        this.nama = nama;
        this.idPegawai = idPegawai;
        this.posisi = posisi;
    }

    public String getNama() {
        return nama;
    }

    public String getIdPegawai() {
        return idPegawai;
    }

    public String getPosisi() {
        return posisi;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setIdPegawai(String idPegawai) {
        this.idPegawai = idPegawai;
    }

    public void setPosisi(String posisi) {
        this.posisi = posisi;
    }

    public abstract String getStatus();
    public abstract double hitungGaji();
}
