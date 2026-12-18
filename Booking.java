package hotel;
public class Booking {
    private String code;
    private int days;
    private boolean paid;
    public Booking(){

    }
    public Booking(String code, int days, boolean paid){
        this.code=code;
        this.days=days;
        this.paid=paid;
    }
    public String getCode(){
        return code;
    }
    public void setCode(String code){
        this.code=code;
    }
    public int getDays(int days){
        return days;
    }
    public void setDays(int days){
        if(days>0){
            this.days=days;
        }
    }
    public boolean isPaid(){
        return paid;
    }
    public void setPaid(boolean paid){
        this.paid=paid;
    }
    public double total(double pricePerDay){
        return pricePerDay * days;
    }
    public void pay(){
        paid=true;
    }
}
