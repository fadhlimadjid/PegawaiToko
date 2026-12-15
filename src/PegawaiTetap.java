
public class PegawaiTetap extends Pegawai {

    private double gajiBulanan;
    private final String status = "Pegawai Tetap";

    public PegawaiTetap(String nama, String idPegawai, String posisi, double gajiBulanan) {
        super(nama, idPegawai, posisi);
        this.gajiBulanan = gajiBulanan;
    }

    public double getGajiBulanan() {
        return gajiBulanan;
    }

    @Override
    public String getStatus() {
        return status;
    }

    public void setGajiBulanan(double gajiBulanan) {
        this.gajiBulanan = gajiBulanan;
    }

    @Override
    public double hitungGaji() {
        return gajiBulanan;
    }
}
