import java.util.Scanner;

public class SlipGaji {
    public static void main(String[] args) {
        double gajiPokok;
        double bonusLembur;
        double gajiLembur;
        double totalGaji;
        String golongan;
        int jamLembur;

        Scanner input = new Scanner(System.in);

        // ── Input ──────────────────────────────────────────────
        while (true) {
            System.out.print("Masukkan Golongan Anda (A / B / C)        : ");
            golongan = input.next().toUpperCase();
 
            if (golongan.equals("A")) {
                gajiPokok = 5000000;
                break;
            } else if (golongan.equals("B")) {
                gajiPokok = 6500000;
                break;
            } else if (golongan.equals("C")) {
                gajiPokok = 9500000;
                break;
            } else {
                System.out.println("  Tidak Ada Golongan \"" + golongan + "\" Golongan Yang Tersedia A, B, atau C.\n");
            }
        }

        while (true) {
            System.out.print("Masukkan Jam Lembur (0 jika tidak lembur) : ");
            if (input.hasNextInt()) {
                jamLembur = input.nextInt();
                if (jamLembur >= 0) {
                    break;
                } else {
                    System.out.println("  Input Tidak Valid! Jam Lembur Negatif!\n");
                }
            } else {
                System.out.println("  Input tidak valid! Tolong Masukkan Angka.\n");
                input.next(); 
            }
        }
        
        //Bonus Lembur
        if (jamLembur == 0) {
            bonusLembur = 0;
        }else if (jamLembur == 1) {
            bonusLembur = 30;
        } else if (jamLembur == 2) {
            bonusLembur = 32;
        } else if (jamLembur == 3) {
            bonusLembur = 34;
        } else if (jamLembur == 4) {
            bonusLembur = 36;
        } else {
            bonusLembur = 38;
        } 

        //Hitung Gaji Lembur & Total
        gajiLembur  = (bonusLembur / 100) * gajiPokok;
        totalGaji   = gajiPokok + gajiLembur;

        //Output
        System.out.println("\n========================================");
        System.out.println("        SLIP GAJI KARYAWAN              ");
        System.out.println("========================================");
        System.out.println("   Golongan            : " + golongan);
        System.out.println("   Jam Lembur          : " + jamLembur + " Jam");
        System.out.println("   Gaji Pokok          : Rp " + gajiPokok );
        System.out.println("   Bonus Lembur   " + (int) bonusLembur + " % : Rp " + (int) gajiLembur);
        System.out.println("----------------------------------------");
        System.out.println("   TOTAL PENGHASILAN   : Rp " + (int) totalGaji);
        System.out.println("========================================");
        input.close();
    }
}
