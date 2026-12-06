public class KonsultasiTeknis extends LayananLaboratorium implements DapatDipesan {
    private String bidangKonsultasi;
    private double tarifKonsultan;
    private int sisaSlot;

    public KonsultasiTeknis(String kode, String nama, double tarifDasar,
            String bidangKonsultasi, double tarifKonsultan, int sisaSlot) {
        super(kode, nama, tarifDasar);
        this.bidangKonsultasi = bidangKonsultasi;
        this.tarifKonsultan = tarifKonsultan;
        this.sisaSlot = sisaSlot;
    }

    @Override
    public double hitungBiaya(int durasi) {
        return (tarifDasar + tarifKonsultan) * durasi;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Jenis        : Konsultasi Teknis");
        System.out.println("Bidang       : " + bidangKonsultasi);
    }

    @Override
    public boolean cekKetersediaan(int durasi) {
        return sisaSlot > 0 && durasi >= 1 && durasi <= 3;
    }

    @Override
    public void prosesPemesanan(String namaPemesan) {
        sisaSlot--;
        System.out.println("Jadwal konsultasi " + bidangKonsultasi + " untuk " + namaPemesan
                + " sudah dicatat. Sisa slot: " + sisaSlot);
    }

    public String getBidangKonsultasi() {
        return bidangKonsultasi;
    }

    public double getTarifKonsultan() {
        return tarifKonsultan;
    }
}
