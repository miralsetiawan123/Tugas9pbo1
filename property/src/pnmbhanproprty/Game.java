
package pnmbhanproprty;

public class Game extends produk{
    public double wktuMain;
    
    public Game(double wktuMain, String judul, String penulis){
        super(judul, penulis);
        this.wktuMain = wktuMain;
    }
    
    public String getInfoProduk(){
       String infoGame = super.getInfoProduk();
       return "jenis : game, " + infoGame + ", Waktu Main (Jam) : " + wktuMain;
    }
    
    
    
}
