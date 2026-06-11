import java.util.Scanner;

public class Main {
    private static MenuManager menuManager = new MenuManager();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            System.out.println("\n===== APLIKASI RESTORAN LINDA =====");
            System.out.println("1. Menu Pelanggan (Pesan)");
            System.out.println("2. Menu Admin (Kelola Menu)");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");
            
            String pilihan = scanner.nextLine();
            switch (pilihan) {
                case "1":
                    handlePemesanan();
                    break;
                case "2":
                    handleManajemenMenu();
                    break;
                case "3":
                    running = false;
                    System.out.println("Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
    }

    private static void handlePemesanan() {
        OrderManager orderManager = new OrderManager();
        boolean memesan = true;

        while (memesan) {
            menuManager.tampilkanMenu();
            System.out.println("\nKetik 'selesai' untuk mengakhiri pesanan.");
            System.out.print("Masukkan ID Menu yang ingin dipesan: ");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("selesai")) {
                memesan = false;
            } else {
                try {
                    int id = Integer.parseInt(input) - 1;
                    if (menuManager.isValidIndex(id)) {
                        MenuItem item = menuManager.getMenuItem(id);
                        System.out.print("Masukkan jumlah untuk " + item.getNama() + ": ");
                        int jumlah = Integer.parseInt(scanner.nextLine());
                        
                        if (jumlah > 0) {
                            orderManager.tambahPesanan(item, jumlah);
                            System.out.println("Berhasil menambahkan ke pesanan.");
                        } else {
                            System.out.println("Jumlah harus lebih dari 0.");
                        }
                    } else {
                        System.out.println("ID Menu tidak ditemukan.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Input tidak valid. Masukkan angka atau 'selesai'.");
                }
            }
        }

        if (!orderManager.isEmpty()) {
            orderManager.cetakStruk();
        }
    }

    private static void handleManajemenMenu() {
        boolean mengelola = true;
        while (mengelola) {
            System.out.println("\n--- MANAJEMEN MENU ---");
            System.out.println("1. Tampilkan Menu");
            System.out.println("2. Tambah Menu Baru");
            System.out.println("3. Ubah Menu");
            System.out.println("4. Hapus Menu");
            System.out.println("5. Kembali");
            System.out.print("Pilih: ");
            
            String pilihan = scanner.nextLine();
            switch (pilihan) {
                case "1":
                    menuManager.tampilkanMenu();
                    break;
                case "2":
                    System.out.print("Nama Menu: ");
                    String nama = scanner.nextLine();
                    System.out.print("Harga: ");
                    double harga = Double.parseDouble(scanner.nextLine());
                    System.out.print("Kategori (Makanan/Minuman): ");
                    String kategori = scanner.nextLine();
                    menuManager.tambahMenu(nama, harga, kategori);
                    break;
                case "3":
                    menuManager.tampilkanMenu();
                    System.out.print("Pilih ID Menu yang akan diubah: ");
                    int idUbah = Integer.parseInt(scanner.nextLine()) - 1;
                    if (menuManager.isValidIndex(idUbah)) {
                        System.out.print("Nama Baru: ");
                        String nBaru = scanner.nextLine();
                        System.out.print("Harga Baru: ");
                        double hBaru = Double.parseDouble(scanner.nextLine());
                        System.out.print("Kategori Baru: ");
                        String kBaru = scanner.nextLine();
                        
                        System.out.print("Konfirmasi perubahan? (Y/N): ");
                        if (scanner.nextLine().equalsIgnoreCase("Y")) {
                            menuManager.ubahMenu(idUbah, nBaru, hBaru, kBaru);
                        }
                    }
                    break;
                case "4":
                    menuManager.tampilkanMenu();
                    System.out.print("Pilih ID Menu yang akan dihapus: ");
                    int idHapus = Integer.parseInt(scanner.nextLine()) - 1;
                    if (menuManager.isValidIndex(idHapus)) {
                        System.out.print("Konfirmasi hapus? (Y/N): ");
                        if (scanner.nextLine().equalsIgnoreCase("Y")) {
                            menuManager.hapusMenu(idHapus);
                        }
                    }
                    break;
                case "5":
                    mengelola = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
    }
}
