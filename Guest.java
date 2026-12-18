package hotel;
public class Guest {
    private String name;
    private int nights;
    private boolean vip;
    public Guest(){

    }
    public Guest(String name, int nights, boolean vip){
        this.name=name;
        this.nights=nights;
        this.vip=vip;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    public int getNights(int nights){
        return nights;
    }
    public void setNights(int nights){
        if(nights>=0){
            this.nights=nights;
        }
    }
    public boolean isVip(){
        return vip;
    }
    public void setVip(boolean vip){
        this.vip=vip;
    }
    public double getPrice(double basePrice){
        if(vip){
            return basePrice * 0.85;
        }
        return basePrice;
    }
    public void makeVip(){
        vip=true;
    }
}
