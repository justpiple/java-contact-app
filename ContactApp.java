import java.util.Scanner;

public class ContactApp {
    private static ContactDatabase database = new ContactDatabase();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean repeat = true;

        while (repeat) {
            displayMenu();
            System.out.print("Pilih menu: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            // add space
            System.out.println();

            switch (choice) {
                case 1:
                    addContact(scanner);
                    break;
                case 2:
                    displayContacts();
                    break;
                case 3:
                    searchContact(scanner);
                    break;
                case 4:
                    deleteContacts(scanner);
                    break;
                case 5:
                    System.out.println("Terima kasih telah menggunakan aplikasi.");
                    repeat = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid! Silakan pilih 1-5.");
            }
        }

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("           APLIKASI KONTAK              ");
        System.out.println("=".repeat(40));
        System.out.println("1. Tambah Kontak");
        System.out.println("2. Lihat Semua Kontak");
        System.out.println("3. Cari Kontak");
        System.out.println("4. Hapus Semua Kontak");
        System.out.println("5. Keluar");
        System.out.println("=".repeat(40));
    }

    private static void addContact(Scanner scanner) {
        System.out.println("=== TAMBAH KONTAK ===");
        System.out.print("Nama: ");
        String name = scanner.nextLine();
        System.out.print("Nomor: ");
        String number = scanner.nextLine();

        database.addContact(new Contact(name, number));
        System.out.println("✓ Kontak berhasil ditambahkan!");
    }

    private static void displayContacts() {
        System.out.println("=== DAFTAR KONTAK ===");

        if (database.isEmpty()) {
            System.out.println("Belum ada kontak yang tersimpan.");
            return;
        }

        System.out.printf("%-5s %-20s%n", "No.", "Nama");
        System.out.println("-".repeat(25));

        int serialNumber = 1;
        for (Contact contact : database.getAllContacts()) {
            System.out.printf("%-5d %-20s%n", serialNumber, contact.getName());
            serialNumber++;
        }

        System.out.println("-".repeat(25));
        System.out.println("Total: " + (serialNumber - 1) + " kontak");
    }

    private static void searchContact(Scanner scanner) {
        System.out.println("=== CARI KONTAK ===");

        if (database.isEmpty()) {
            System.out.println("Belum ada kontak untuk dicari.");
            return;
        }

        System.out.print("Masukkan nama yang dicari: ");
        String searchTerm = scanner.nextLine();

        Contact result = database.searchContact(searchTerm);
        if (result != null) {
            System.out.println("✓ Kontak ditemukan:");
            System.out.println(result.toString());
        } else {
            System.out.println("✗ Kontak dengan nama \"" + searchTerm + "\" tidak ditemukan.");
        }
    }

    private static void deleteContacts(Scanner scanner) {
        System.out.println("=== HAPUS SEMUA KONTAK ===");

        if (database.isEmpty()) {
            System.out.println("Tidak ada kontak untuk dihapus.");
            return;
        }

        System.out.print("Yakin ingin menghapus semua kontak? (y/n): ");
        String confirmation = scanner.nextLine();

        if (confirmation.equalsIgnoreCase("y")) {
            database.deleteAllContacts();
            System.out.println("✓ Semua kontak berhasil dihapus.");
        } else {
            System.out.println("Penghapusan dibatalkan.");
        }
    }
}