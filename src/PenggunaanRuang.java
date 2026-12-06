public class PenggunaanRuang extends LayananLaboratorium implements DapatDipesan {
    private int kapasitas;
    private double biayaKebersihan;
    private boolean sedangDipakai = false;

    public PenggunaanRuang(String kode, String nama, double tarifDasar,
            int kapasitas, double biayaKebersihan) {
        super(kode, nama, tarifDasar);
        this.kapasitas = kapasitas;
        this.biayaKebersihan = biayaKebersihan;
    }

    @Override
    public double hitungBiaya(int durasi) {
        return (tarifDasar * durasi) + biayaKebersihan;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Jenis        : Penggunaan Ruang Praktik");
        System.out.println("Kapasitas    : " + kapasitas + " orang");
    }

    @Override
    public boolean cekKetersediaan(int durasi) {
        return !sedangDipakai && durasi >= 1 && durasi <= 8;
    }

    @Override
    public void prosesPemesanan(String namaPemesan) {
        sedangDipakai = true;
        System.out.println("Ruang " + namaLayanan + " dipesan oleh " + namaPemesan
                + ". Status ruang sekarang: terpakai");
    }

    public int getKapasitas() {
        return kapasitas;
    }

    public double getBiayaKebersihan() {
        return biayaKebersihan;
    }
}