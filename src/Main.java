
class Main {

    public static void main(String[] args) {
        Pegawai[] daftarPegawai = {
            new PegawaiTetap("Majid", "12345", "Kasir", 3000000),
            new PegawaiHarian("Asep", "123123", "OB", 80, 20000)
        };

        System.out.println();
        System.out.println("DATA PEGAWAI TOKO");
        System.out.println("------------------------------------------------------");
        for (Pegawai pegawai : daftarPegawai) {
            System.out.println("Nama        : " + pegawai.getNama());
            System.out.println("ID Pegawai  : " + pegawai.getIdPegawai());
            System.out.println("Posisi      : " + pegawai.getPosisi());
            System.out.println("Status      : " + pegawai.getStatus());
            System.out.println("Gaji        : " + pegawai.hitungGaji());
            System.out.println("------------------------------------------------------");
        }
    }
}
