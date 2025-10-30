import java.util.InputMismatchException;
import java.util.Scanner;

public class KopiSenjaApp27 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int totalPelangganKeseluruhan = 0;
        int totalItemTerjualKeseluruhan = 0;
        int jumlahCabang = 0;

        while (true) {
            try {
                System.out.print("Jumlah cabang kafe: ");
                jumlahCabang = scanner.nextInt();
                if (jumlahCabang > 0) {
                    break;
                } else {
                    System.out.println("Jumlah cabang harus lebih dari 0.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Input tidak valid. Masukkan angka (misalnya: 2).");
                scanner.next();
            }
        }
        
        System.out.println("\n=== Input Penjualan Per Cabang ===");
        
        for (int i = 1; i <= jumlahCabang; i++) {
            System.out.println("\n--- Cabang " + i + " ---");
            
            int totalPelangganCabang = 0;
            int totalItemTerjualCabang = 0;
            int jumlahPelanggan = 0;
            
            while (true) {
                try {
                    System.out.print("Jumlah pelanggan: ");
                    jumlahPelanggan = scanner.nextInt();
                    if (jumlahPelanggan >= 0) {
                        totalPelangganCabang = jumlahPelanggan;
                        break;
                    } else {
                        System.out.println("Jumlah pelanggan tidak boleh negatif.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Input tidak valid. Masukkan angka.");
                    scanner.next();
                }
            }
            
            for (int j = 1; j <= jumlahPelanggan; j++) {
                while (true) {
                    try {
                        System.out.print("- Pelanggan " + j + " memesan berapa item? ");
                        int itemPesanan = scanner.nextInt();
                        
                        if (itemPesanan >= 1) { 
                            totalItemTerjualCabang += itemPesanan;
                            break;
                        } else {
                            System.out.println("Pelanggan harus memesan minimal 1 item.");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Input tidak valid. Masukkan angka.");
                        scanner.next();
                    }
                }
            }
            
            System.out.println("\nCabang " + i + ":");
            System.out.println("- Pelanggan: " + totalPelangganCabang + " orang");
            System.out.println("- Item terjual: " + totalItemTerjualCabang);
            
            totalPelangganKeseluruhan += totalPelangganCabang;
            totalItemTerjualKeseluruhan += totalItemTerjualCabang;
        }

        System.out.println("\nTotal seluruh Cabang:");
        System.out.println("Pelanggan: " + totalPelangganKeseluruhan + " orang");
        System.out.println("Item terjual: " + totalItemTerjualKeseluruhan + " item");
        
        scanner.close();
    }
}