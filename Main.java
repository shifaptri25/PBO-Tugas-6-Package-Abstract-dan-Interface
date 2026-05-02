import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Laptop myLaptop = null; 

        // 1. MENU PEMILIHAN LAPTOP
        System.out.println("=== Pilih Laptop yang Ingin Digunakan ===");
        System.out.println("1. Lenovo");
        System.out.println("2. Toshiba");
        System.out.println("3. MacBook");
        System.out.println("4. Asus");
        System.out.print("Masukkan pilihan Anda (1/2/3/4): ");
        int pilihan = input.nextInt();
        input.nextLine(); // Trik Java: Membersihkan sisa 'Enter' dari nextInt() sebelumnya

        // 2. MENGISI WADAH SESUAI PILIHAN
        switch (pilihan) {
            case 1:
                myLaptop = new Lenovo();
                System.out.println("Anda memilih Lenovo.");
                break;
            case 2:
                myLaptop = new Toshiba();
                System.out.println("Anda memilih Toshiba.");
                break;
            case 3:
                myLaptop = new MacBook();
                System.out.println("Anda memilih MacBook.");
                break;
            case 4:
                myLaptop = new Asus();
                System.out.println("Anda memilih Asus.");
                break;
            default:
                System.out.println("Pilihan tidak valid! Secara default memilih Lenovo.");
                myLaptop = new Lenovo();
                break;
        }

        // 3. MEMBERIKAN LAPTOP YANG SUDAH DIPILIH KEPADA USER
        LaptopUser asep = new LaptopUser(myLaptop);

        // 4. MENU KONTROL LAPTOP
        System.out.println("\n=== Sistem Kontrol Laptop ===");
        System.out.println("Ketik 'ON' untuk menyalakan laptop");
        System.out.println("Ketik 'OFF' untuk mematikan laptop");
        System.out.println("Ketik 'UP' untuk menambah volume");
        System.out.println("Ketik 'DOWN' untuk mengurangi volume");
        System.out.println("Ketik 'EXIT' untuk keluar dari program");
        System.out.println("=============================");

        while (true) {
            System.out.print("\nMasukkan perintah: ");
            String command = input.nextLine().toUpperCase();

            if (command.equals("EXIT")) {
                System.out.println("Program dihentikan.");
                break; 
            }

            switch (command) {
                case "ON":
                    asep.turnOnLaptop();
                    break;
                case "OFF":
                    asep.turnOffLaptop();
                    break;
                case "UP":
                    asep.makeLaptopLouder();
                    break;
                case "DOWN":
                    asep.makeLaptopSilence();
                    break;
                default:
                    System.out.println("Perintah tidak dikenali. Silakan coba lagi.");
                    break;
            }
        }
        
        input.close();
    }
}