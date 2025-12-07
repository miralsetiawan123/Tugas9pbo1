
package pnmbhanproprty;

public class produk {
   public String judul;
   public String penulis;
    
    public produk(String judul, String penulis){
        this.judul = judul;
        this.penulis = penulis;
    }
    
    public String getInfoProduk(){
        return judul + " Oleh : " + penulis;
    }
    
}
