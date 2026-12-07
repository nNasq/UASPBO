import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<LayananLaboratorium> daftar = new ArrayList<LayananLaboratorium>();
        daftar.add(new PeminjamanPerangkat("PRG-01", "Pinjam Oscilloscope", 25000, "Oscilloscope Digital", 15000, 2));
        daftar.add(new PenggunaanRuang("RNG-01", "Lab Jaringan", 50000, 30, 20000));
        daftar.add(new KonsultasiTeknis("KON-01", "Konsultasi Basis Data", 30000, "Basis Data", 70000, 5));

        daftar.add(new PeminjamanPerangkat("PRG-02", "Pinjam Router", 20000, "Router Cisco", 10000, 3));

        int[] durasi = { 3, 4, 2, 10 };

        PengelolaLayanan pengelola = new PengelolaLayanan("Nanas");

        for (int i = 0; i < daftar.size(); i++) {
            System.out.println("=============== Layanan " + (i + 1) + " ===============");
            LayananLaboratorium l = daftar.get(i);
            pengelola.prosesLayanan(l, durasi[i]);
            pengelola.tampilkanDetailKhusus(l);
            System.out.println();
        }
    }
}
