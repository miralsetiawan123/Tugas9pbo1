
package luassegitiga;

public class Segitiga {
    protected double alas;
    protected double tinggi;
    
    public Segitiga(double alas, double tinggi){
        this.alas = alas;
        this.tinggi = tinggi;
        
    }
    
    protected double HitungLuas(){
        return 0.5 * alas * tinggi;
    }
    
}
