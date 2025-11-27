public class Getter_Setter {

public static void main(String args[]){

    Pen p1 = new Pen(); // created a pen object called p1
    p1.setColor("Blue") ;
    System.out.println(p1.getColor());
    
    p1.setTip(5);
    System.out.println(p1.getTip());

    p1.setColor("Yellow");
    System.out.println(p1.getColor());

    BankAccount myAcc = new BankAccount();
    myAcc.username ="Ranjay Parajapati";
    myAcc.password = "asc9d88483";/*this is seem to error but it is 
    not an error it is privated to can't be access*/

     }   
}
class Pen {
    //properties  + function 
    private String color;
    private int tip ;
    String getColor(){
        return this.color;

    }
    int getTip() {
        return this.tip;
    }

    void setColor(String newColor){
        this.color = newColor;
    }

    void setTip(int tip){
        this.tip = tip;

    }
}
