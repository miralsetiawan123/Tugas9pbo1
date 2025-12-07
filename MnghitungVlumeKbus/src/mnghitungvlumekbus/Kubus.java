
package mnghitungvlumekbus;

public class Kubus {
    private double sisi;
    
    public Kubus(double sisi){
        this.sisi = sisi;
    }
    
    private double HitungVolume(){
        return sisi * sisi * sisi;
    }
    
    public void tampilvolume(){
        System.out.println("Volume kubus : " + HitungVolume());
    }
}
