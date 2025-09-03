package week1.alexwawo.id.ac.umn;

public class Dukun {
	int berapaX;
	String nama;
	
	Dukun(String nama, int keahlian){
		this.nama = nama;
		this.berapaX = keahlian;
	}
	
	int gandakanUang(int uang){
		return this.berapaX * uang;
	}
}
