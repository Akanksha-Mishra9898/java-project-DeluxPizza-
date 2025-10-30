public class pizzabillgeneration {
    public static void main(String[] args) {
        pizza basePizza= new pizza(false);
        basePizza.addExtraCheese();
        basePizza.addExtraToppings();
        basePizza.takeaway();
        basePizza.getBill();

        DeluxPizza dp=new DeluxPizza(true);
        // dp.getBill();
        // dp.addExtraCheese();
        // dp.addExtraToppings();
        // dp.takeaway();
    }
}

class pizza{
        private int price;
        private Boolean veg;
        private int extraCheesePrice=100;
        private int extraToppingsPrice=150;
        private int backPackPrice=20;
        private int basePizzaPrice=400;
        private boolean isExtraCheeseAdded=false;
        private boolean isExtraToppingsAdded=false;
        private boolean isoptedTakeAway=false;

        public  pizza(Boolean veg){
            this.veg=veg;
            if(this.veg){
                this.price=300;
            }
            else{
                this.price=400;
            }
            
        }
        public void addExtraCheese(){
            isExtraCheeseAdded=true;
           
           this.price+=extraCheesePrice;
        }

        public void addExtraToppings(){
            isExtraToppingsAdded=true;
            
             this.price+=extraToppingsPrice;
        }
        public void takeaway(){
            isoptedTakeAway=true;
           
             this.price+=backPackPrice;
        }
        public void getBill(){
            String bill=" ";
          System.out.println("Pizza :"+ basePizzaPrice);
          if(isExtraCheeseAdded){
            bill+="Extra cheese added :  "+extraCheesePrice+ "\n";
          }
          if(isExtraToppingsAdded){
            bill+="Extra Toppings added :  "+extraToppingsPrice+ "\n";
          }
          if(isoptedTakeAway){
            bill+="Take away:  "+backPackPrice+ "\n";
          }
          bill+="Bill :"+this.price+  "\n";
          System.out.println(bill);
        }
}

 class DeluxPizza extends pizza{
    public DeluxPizza(Boolean veg){
        super(veg);
        super.addExtraCheese();
        super.addExtraToppings();
    }
    public void addExtraCheese(){

    }
    public void addExtraToppings(){
        
    }
}