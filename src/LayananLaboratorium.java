public abstract class LayananLaboratorium {
    protected String kodeLayanan;
    protected String namaLayanan;
    protected double tarifDasar;

    public LayananLaboratorium(String kodeLayanan, String namaLayanan, double tarifDasar) {
        this.kodeLayanan = kodeLayanan;
        this.namaLayanan = namaLayanan;
        this.tarifDasar = tarifDasar;
    }

    public void tampilkanInfo() {
        System.out.println("Kode Layanan : " + kodeLayanan);
        System.out.println("Nama Layanan : " + namaLayanan);
        System.out.println("Tarif Dasar  : " + format(tarifDasar));
    }

    public abstract double hitungBiaya(int durasi);

    public double hitungBiaya(int durasi, double diskon) {
        double total = hitungBiaya(durasi);
        return total - (total * diskon / 100);
    }

    public String getKodeLayanan() {
        return kodeLayanan;
    }

    public String getNamaLayanan() {
        return namaLayanan;
    }

    public static String format(double angka) {
        return String.format("Rp%,.0f", angka).replace(',', '.');
    }
}
