
public class PegawaiHarian extends Pegawai {

    private int jamKerja;
    private double upahPerJam;
    private final String status = "Pegawai Harian";

    public PegawaiHarian(String nama, String idPegawai, String posisi, int jamKerja, double upahPerJam) {
        super(nama, idPegawai, posisi);
        this.jamKerja = jamKerja;
        this.upahPerJam = upahPerJam;
    }

    public int getJamKerja() {
        return jamKerja;
    }

    public double getUpahPerJam() {
        return upahPerJam;
    }

    @Override
    public String getStatus() {
        return status;
    }

    public void setJamKerja(int jamKerja) {
        this.jamKerja = jamKerja;
    }

    public void setUpahPerJam(double upahPerJam) {
        this.upahPerJam = upahPerJam;
    }

    @Override
    public double hitungGaji() {
        return jamKerja * upahPerJam;
    }
;
}
