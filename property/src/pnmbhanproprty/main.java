
package pnmbhanproprty;

public class main {
    public static void main(String[] args) {
        Komik k = new Komik(160, "Naruto Shipuden", "Masashi Kishimoto");
        Game g = new Game(87.5, "Grand Theft Auto Vl Trailer 2", "Rocstar");
        
        System.out.println(k.getInfoProduk());
        System.out.println(g.getInfoProduk());
    }
}
