import java.util.ArrayList;
import java.util.List;

public class MenuManager {
    private List<MenuItem> daftarMenu;

    public MenuManager() {
        daftarMenu = new ArrayList<>();
        initMenu();
    }

    private void initMenu() {
        // Inisialisasi menu awal (minimal 4 per kategori)
        daftarMenu.add(new MenuItem("Nasi Goreng Spesial", 25000, "Makanan"));
        daftarMenu.add(new MenuItem("Mie Ayam Bakso", 20000, "Makanan"));
        daftarMenu.add(new MenuItem("Ayam Bakar Madu", 30000, "Makanan"));
        daftarMenu.add(new MenuItem("Sate Kambing", 45000, "Makanan"));
        daftarMenu.add(new MenuItem("Gado-Gado", 18000, "Makanan"));

        daftarMenu.add(new MenuItem("Es Teh Manis", 5000, "Minuman"));
        daftarMenu.add(new MenuItem("Es Jeruk", 7000, "Minuman"));
        daftarMenu.add(new MenuItem("Jus Alpukat", 15000, "Minuman"));
        daftarMenu.add(new MenuItem("Kopi Susu", 12000, "Minuman"));
        daftarMenu.add(new MenuItem("Soda Gembira", 18000, "Minuman"));
    }

    public void tampilkanMenu() {
        System.out.println("\n=== DAFTAR MENU RESTORAN ===");
        System.out.println("ID  | " + String.format("%-20s | %-13s | %s", "Nama Menu", "Harga", "Kategori"));
        System.out.println("-------------------------------------------------------------");
        
        System.out.println("[ MAKANAN ]");
        for (int i = 0; i < daftarMenu.size(); i++) {
            if (daftarMenu.get(i).getKategori().equalsIgnoreCase("Makanan")) {
                System.out.printf("%-3d | %s\n", (i + 1), daftarMenu.get(i).toString());
            }
        }

        System.out.println("\n[ MINUMAN ]");
        for (int i = 0; i < daftarMenu.size(); i++) {
            if (daftarMenu.get(i).getKategori().equalsIgnoreCase("Minuman")) {
                System.out.printf("%-3d | %s\n", (i + 1), daftarMenu.get(i).toString());
            }
        }
    }

    public void tambahMenu(String nama, double harga, String kategori) {
        daftarMenu.add(new MenuItem(nama, harga, kategori));
        System.out.println("Menu berhasil ditambahkan!");
    }

    public void ubahMenu(int index, String nama, double harga, String kategori) {
        if (isValidIndex(index)) {
            MenuItem item = daftarMenu.get(index);
            item.setNama(nama);
            item.setHarga(harga);
            item.setKategori(kategori);
            System.out.println("Menu berhasil diubah!");
        }
    }

    public void hapusMenu(int index) {
        if (isValidIndex(index)) {
            daftarMenu.remove(index);
            System.out.println("Menu berhasil dihapus!");
        }
    }

    public MenuItem getMenuItem(int index) {
        if (isValidIndex(index)) {
            return daftarMenu.get(index);
        }
        return null;
    }

    public boolean isValidIndex(int index) {
        return index >= 0 && index < daftarMenu.size();
    }

    public int getJumlahMenu() {
        return daftarMenu.size();
    }
}
