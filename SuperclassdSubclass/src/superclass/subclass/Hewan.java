
package superclass.subclass;

public class Hewan {
   public String jeniskaki;
    
    void setJeniskaki(String jeniskaki){
        this.jeniskaki = jeniskaki;
    }
    
     void InfoJenis(){
        System.out.println("- Hewan Berkaki " + jeniskaki);
        
    }
    
public void contoh(String contoh){
        System.out.println("- Hewan Berkaki " + jeniskaki + ":" + contoh);
    }
    
}
