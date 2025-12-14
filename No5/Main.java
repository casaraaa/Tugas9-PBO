package No5;

//Main class
public class Main {
	public static void main(String[] args) {
		
     	Komik komik = new Komik("Naruto", "Masashi Kishimoto");
     	Games game = new Games("Minecraft", "Markus Persson");

     	komik.getInfoProduk();
     	game.getInfoProduk();
 	}
}