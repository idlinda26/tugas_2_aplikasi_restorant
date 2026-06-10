import java.util.ArrayList;
import java.util.List;

public class OrderManager {
    private List<OrderItem> pesanan;
    private final double PAJAK_PERSEN = 0.10;
    private final double BIAYA_PELAYANAN = 20000;

    public OrderManager() {
        pesanan = new ArrayList<>();
    }

    public void tambahPesanan(MenuItem item, int jumlah) {
        pesanan.add(new OrderItem(item, jumlah));
    }

    public void cetakStruk() {
        if (pesanan.isEmpty()) {
            System.out.println("Belum ada pesanan.");
            return;
        }

        double subtotal = 0;
        double diskon = 0;
        String infoPromo = "Tidak ada promo aktif.";
        
        System.out.println("\n========================================");
        System.out.println("           STRUK PEMBAYARAN             ");
        System.out.println("========================================");
        System.out.printf("%-20s %-5s %-10s\n", "Item", "Qty", "Total");
        System.out.println("----------------------------------------");

        for (OrderItem oi : pesanan) {
            System.out.printf("%-20s %-5d Rp %-10.0f\n", 
                oi.getItem().getNama(), oi.getJumlah(), oi.getTotalHarga());
            subtotal += oi.getTotalHarga();
        }

        // Logika Promo Otomatis (Sesuai masukan dosen)
        // 1. Diskon 10% jika total > 100.000
        if (subtotal > 100000) {
            diskon = subtotal * 0.10;
            infoPromo = "Diskon 10% (Belanja > 100rb)";
        }

        // 2. Beli 1 Gratis 1 Minuman jika total > 50.000
        // (Dalam implementasi ini, kita berikan info bahwa promo aktif)
        boolean promoMinuman = false;
        if (subtotal > 50000) {
            for (OrderItem oi : pesanan) {
                if (oi.getItem().getKategori().equalsIgnoreCase("Minuman")) {
                    promoMinuman = true;
                    break;
                }
            }
        }

        double totalSetelahDiskon = subtotal - diskon;
        double pajak = totalSetelahDiskon * PAJAK_PERSEN;
        double totalAkhir = totalSetelahDiskon + pajak + BIAYA_PELAYANAN;

        System.out.println("----------------------------------------");
        System.out.printf("%-25s : Rp %-10.0f\n", "Subtotal", subtotal);
        if (diskon > 0) {
            System.out.printf("%-25s : -Rp %-10.0f\n", "Diskon", diskon);
        }
        System.out.printf("%-25s : Rp %-10.0f\n", "Pajak (10%)", pajak);
        System.out.printf("%-25s : Rp %-10.0f\n", "Biaya Pelayanan", BIAYA_PELAYANAN);
        System.out.println("----------------------------------------");
        System.out.printf("%-25s : Rp %-10.0f\n", "TOTAL AKHIR", totalAkhir);
        System.out.println("========================================");
        System.out.println("Promo Aktif: " + infoPromo);
        if (promoMinuman) {
            System.out.println("Bonus: Promo Beli 1 Gratis 1 Minuman Aktif!");
        }
        System.out.println("========================================");
        System.out.println("      Terima Kasih Atas Kunjungan Anda   ");
        System.out.println("========================================\n");
    }

    public boolean isEmpty() {
        return pesanan.isEmpty();
    }
}
