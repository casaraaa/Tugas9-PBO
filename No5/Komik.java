package No5;

class Komik extends Produk {

	public Komik(String judul, String penulis) {
		super(judul, penulis);
 	}

	public void getInfoProduk() {
		System.out.println("Komik: " + this.judul + " oleh " + this.penulis);
 	}
}