package No5;

class Games extends Produk {

	public Games(String judul, String penulis) {
		super(judul, penulis);
	}

	public void getInfoProduk() {
		System.out.println("Game: " + this.judul + " oleh " + this.penulis);
	}
}
