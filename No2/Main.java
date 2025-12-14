package No2;

public class Main {
	public static void main(String[] args) {
   
		Segitiga segitiga = new Segitiga();
   
		segitiga.alas = 2;
		segitiga.tinggi = 3;
    
		double luas = segitiga.hitungLuas();
		System.out.println("Alas :" + segitiga.alas);
		System.out.println("Tinggi :" + segitiga.tinggi);
		System.out.println("Luas segitiga : " + luas);
	}
}