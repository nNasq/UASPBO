public class PengelolaLayanan {
    private String namaPemesan;

    public PengelolaLayanan(String namaPemesan) {
        this.namaPemesan = namaPemesan;
    }

    public void prosesLayanan(LayananLaboratorium layanan, int durasi) {
        layanan.tampilkanInfo();
        System.out.println("Durasi       : " + durasi);

        double biaya = layanan.hitungBiaya(durasi);
        System.out.println("Biaya        : " + LayananLaboratorium.format(biaya));
        System.out.println("Biaya diskon 10% : "
                + LayananLaboratorium.format(layanan.hitungBiaya(durasi, 10)));

        if (layanan instanceof DapatDipesan) {
            DapatDipesan pesanan = (DapatDipesan) layanan;
            if (pesanan.cekKetersediaan(durasi)) {
                pesanan.prosesPemesanan(namaPemesan);
            } else {
                System.out.println("Pemesanan GAGAL: layanan tidak tersedia / durasi melebihi batas");
            }
        }
    }

    public void tampilkanDetailKhusus(LayananLaboratorium layanan) {
        if (layanan instanceof PeminjamanPerangkat) {
            PeminjamanPerangkat p = (PeminjamanPerangkat) layanan;
            System.out.println("Detail Perangkat: " + p.getJenisPerangkat()
                    + ", biaya perawatan " + LayananLaboratorium.format(p.getBiayaPerawatan()));
        } else if (layanan instanceof PenggunaanRuang) {
            PenggunaanRuang r = (PenggunaanRuang) layanan;
            System.out.println("Detail Kapasitas ruang: " + r.getKapasitas()
                    + " orang, biaya kebersihan " + LayananLaboratorium.format(r.getBiayaKebersihan()));
        } else if (layanan instanceof KonsultasiTeknis) {
            KonsultasiTeknis k = (KonsultasiTeknis) layanan;
            System.out.println("Detail Bidang: " + k.getBidangKonsultasi()
                    + ", tarif konsultan " + LayananLaboratorium.format(k.getTarifKonsultan()));
        }
    }
}
