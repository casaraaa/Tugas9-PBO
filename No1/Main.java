package No1;

//import tes.Hewan;
//import tes.HewanDelapanKaki;
//import tes.HewanDuaKaki;
//import tes.HewanEmpatKaki;
//import tes.HewanEnamKaki;

public class Main {
    public static void main(String[] args) {

        // Menggunakan superclass Hewan
        Hewan hewan = new Hewan(0);
        hewan.tampilkan();


        BerkakiDua duaKaki = new BerkakiDua();
        duaKaki.tampilkan();

        BerkakiEmpat empatKaki = new BerkakiEmpat();
        empatKaki.tampilkan();

        BerkakiEnam enamKaki = new BerkakiEnam();
        enamKaki.tampilkan();

        BerkakiDelapan delapanKaki = new BerkakiDelapan();
        delapanKaki.tampilkan();
    }
}