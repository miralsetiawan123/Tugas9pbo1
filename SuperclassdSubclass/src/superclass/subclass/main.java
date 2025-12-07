
package superclass.subclass;


public class main {
    public static void main(String[] args) {
        
        Hewan dua = new HewanBerkakiDua();
        dua.setJeniskaki("dua");
        
        Hewan enam =  new HewanBerkakiEnam();
        enam.setJeniskaki("enam");
        
        Hewan empat = new HewanBerkakiEmpat();
        empat.setJeniskaki("empat");
        
        Hewan delapan = new HewanBerkakiDelapan();
        delapan.setJeniskaki("delapan");
        
        System.out.println("Macam-macam Hewan");
        dua.InfoJenis();
        enam.InfoJenis();
        empat.InfoJenis();
        delapan.InfoJenis();
        
        System.out.println("Contoh-contoh Hewan");
        dua.contoh(" Kangguru, Ayam, bebek, dll ");
        enam.contoh(" Capung, Nyamuk, Kupu-kupu, dll");
        empat.contoh(" Kucing, Anjing, Kuda, dll");
        delapan.contoh(" Kepiting, Belalang, Laba-laba, dll");
    }
    
}
