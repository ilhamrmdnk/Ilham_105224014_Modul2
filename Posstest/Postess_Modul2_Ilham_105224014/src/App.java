import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        System.out.println("=== SISTEM PAYROLL PERUSAHAAN ===");

        // Inputan
        System.out.print("Nama Karyawan : ");
        String nama = input.nextLine();

        System.out.print("Gaji Pokok (Rp) : ");
        double gajiPokok = input.nextDouble();

        System.out.print("Jumlah Jam Lembur : ");
        int jamLembur = input.nextInt();

        //Upah Lembur/Jam
        double upahLemburPerJam = gajiPokok / 173;

        // 2. Total unag Lembur
        double totalUangLembur = jamLembur * upahLemburPerJam;

        // 3. Bruto
        double gajiKotor = gajiPokok + totalUangLembur;

        // 4. Pajak Penghasilan (5% gaji kotor)
        double pajak = 0.05 * gajiKotor;

        // 5. Potongan BPJS (1% gaji pokok)
        double bpjs = 0.01 * gajiPokok;

        // 6. Gaji Bersih 
        double gajiBersih = gajiKotor - pajak - bpjs;

        // Output
        System.out.println("=== SLIP GAJI ===");
        System.out.println("Karyawan            : " + nama);
        System.out.println("Upah Lembur/Jam     : Rp " + upahLemburPerJam);
        System.out.println("Total Uang Lembur   : Rp " + totalUangLembur);
        System.out.println("Gaji Bruto          : Rp " + gajiKotor);
        System.out.println("-----------------------------------");
        System.out.println("Potongan Pajak (5%) : Rp " + pajak);
        System.out.println("Potongan BPJS (1%)  : Rp " + bpjs);
        System.out.println("-----------------------------------");
        System.out.println("GAJI BERSIH         : Rp " + gajiBersih);

        input.close();
    }
}