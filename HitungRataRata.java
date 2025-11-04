package LtihanUKL;
import java.util.Scanner;

public class HitungRataRata {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("============= PROGRAM REKAP NILAI UJIAN =============");
        
        System.out.print("Masukkan jumlah siswa : ");
        int jumlahSiswa = input.nextInt();
        double totalNilai = 0;

        System.out.println(" ");
        
        // menggunakan perulangan input nilai sesuai dari jumlah siswa
        for (int i = 1; i <= jumlahSiswa; i++) {
            System.out.print("Masukkan nilai siswa ke-" + i + " : ");
            double nilai = input.nextDouble();
            totalNilai += nilai;
        }
        double rataRata = totalNilai / jumlahSiswa;
        System.out.println("____________________________________");
        System.out.println(" ");
        System.out.printf("Rata-rata nilai dari " + jumlahSiswa + " siswa adalah : " + rataRata);


        
    }
}
