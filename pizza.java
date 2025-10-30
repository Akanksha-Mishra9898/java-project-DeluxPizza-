public class pizza {
    
    private  int price;
    private boolean veg;
    public void pizza(boolean veg){
        this.veg=veg;
        if(this.veg){
            this.price=350;
        }
        else{
            this.price=400;
        }
    }
    int extracheese=100;
    int extratopping=100;
    int carrybag=20;

    public void cheese(){
        System.out.println("Extra cheese added : $100");
        this.price+=extracheese;
    }

    public void topping(){
        System.out.println("Extra topping added : $100");
        this.price+=extratopping;
    }

    public void carrybag(){
        System.out.println("Extra price for carrybag : $20");
        this.price+=carrybag;
    }
    public void setPrice(){
        System.out.println("Total bill : "+this.price);
    }
    public static void main(String[] args) {
        pizza p1=new pizza();
        p1.pizza(false);
        p1.cheese();
        p1.topping();
        p1.carrybag();
        p1.setPrice();
    }
}
