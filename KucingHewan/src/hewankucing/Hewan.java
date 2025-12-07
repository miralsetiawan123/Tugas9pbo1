package hewankucing;

public class Hewan {
    String nama;
    String jenis;

    public Hewan() {
       nama = "Tiddak diketahui";
       jenis = "Tidak diketahui";
    }

    public void setNama(String nama) {
        this.nama = nama;
    }
    
    public void setJenis(String jenis){
        this.jenis = jenis;
    }
    
    public void info(){
        System.out.println("Nama Hewan : " + nama);
        System.out.println("Jenis Hewan : " + jenis);
        System.out.println("-------------------");
    }

    public void makan(){
        System.out.println(nama + " sedang makan.");
    }
    
}
