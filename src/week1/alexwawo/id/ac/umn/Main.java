package week1.alexwawo.id.ac.umn;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // SAYA MELAKUKAN PERUBAHAN.

        // Minta input jumlah mahasiswa
        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlahMahasiswa = scanner.nextInt();
        scanner.nextLine(); // Membuang newline

        // Deklarasi array 2 dimensi
        // Kolom 0: Nama, Kolom 1: NIM, Kolom 2: Nilai
        String[][] dataMahasiswa = new String[jumlahMahasiswa][3];

        // Looping untuk input data mahasiswa
        for (int i = 0; i < jumlahMahasiswa; i++) {
            System.out.println("\nInput data mahasiswa ke-" + (i + 1));
            System.out.print("Masukkan Nama: ");
            dataMahasiswa[i][0] = scanner.nextLine();
            
            System.out.print("Masukkan NIM: ");
            dataMahasiswa[i][1] = scanner.nextLine();
            
            System.out.print("Masukkan Nilai: ");
            dataMahasiswa[i][2] = scanner.nextLine();
        }

        // Tampilkan semua data mahasiswa
        System.out.println("\n--- Data Mahasiswa ---");
        System.out.println("No.\tNama\t\tNIM\t\tNilai");
        for (int i = 0; i < jumlahMahasiswa; i++) {
            System.out.println((i + 1) + ".\t" + 
                               dataMahasiswa[i][0] + "\t\t" +
                               dataMahasiswa[i][1] + "\t\t" +
                               dataMahasiswa[i][2]);
        }

        scanner.close();
    }
}