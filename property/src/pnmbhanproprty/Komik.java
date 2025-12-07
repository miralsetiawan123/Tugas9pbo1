
package pnmbhanproprty;

public class Komik extends produk{
    public int JmlHlmn;
    
    public Komik(int JmlHlmn, String judul, String penulis){
        super(judul, penulis);
        this.JmlHlmn = JmlHlmn;
        
    }
    
    public String getInfoProduk(){
        String InfoHalaman = super.getInfoProduk();
        return "jenis : komik, " +  InfoHalaman + ", jumlah halaman: " + JmlHlmn;
    }
    
    
}

