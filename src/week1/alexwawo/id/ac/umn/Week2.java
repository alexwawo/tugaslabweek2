package week1.alexwawo.id.ac.umn;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Week2 {

	public static void main(String[] args) throws IOException {
		Scanner scanner = new Scanner(System.in);
		String nama;
		System.out.println("Siapa nama kamu?");
		nama = scanner.nextLine();
		System.out.println("Selamat datang " + nama);
		
		InputStreamReader isr = new InputStreamReader(System.in);
		BufferedReader br = new BufferedReader(isr);
		System.out.println("Berapa usia kamu?");
		String usia = br.readLine();
		System.out.println("Usia kamu " + usia);
	}

}
