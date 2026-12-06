public class PeminjamanPerangkat extends LayananLaboratorium implements DapatDipesan {
    private String jenisPerangkat;
    private double biayaPerawatan;
    private int stok;

    public PeminjamanPerangkat(String kode, String nama, double tarifDasar,
            String jenisPerangkat, double biayaPerawatan, int stok) {
        super(kode, nama, tarifDasar);
        this.jenisPerangkat = jenisPerangkat;
        this.biayaPerawatan = biayaPerawatan;
        this.stok = stok;
    }

    @Override
    public double hitungBiaya(int durasi) {
        return (tarifDasar * durasi) + biayaPerawatan;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Jenis        : Peminjaman Perangkat");
        System.out.println("Perangkat    : " + jenisPerangkat + " (stok " + stok + ")");
    }

    @Override
    public boolean cekKetersediaan(int durasi) {
        return stok > 0 && durasi > 0 && durasi <= 7;
    }

    @Override
    public void prosesPemesanan(String namaPemesan) {
        stok--;
        System.out.println(namaPemesan + " berhasil meminjam " + jenisPerangkat
                + ". Sisa stok: " + stok);
    }

    public String getJenisPerangkat() {
        return jenisPerangkat;
    }

    public double getBiayaPerawatan() {
        return biayaPerawatan;
    }
}
