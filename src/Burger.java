import java.math.BigDecimal;

public class Burger extends Item{

    private String type;
    private int size;
    private float baseprice;
    private int countToppings;
    private float burgerCost;
    private int maxToppings = 3;
    private boolean disableToppingsCost = false;
    private String topping1;
    private String topping2;
    private String topping3;



    public Burger(){

    this.type = "regular";
    this.size = 0;
    this.burgerCost = 2.50f;

    }



    public Burger(String type,float price){
        super(type,price);
        this.type = type;
        this.burgerCost = baseprice;

        switch(type){
            case "cheese":
                this.burgerCost = 5.00f;
                break;
            case "ham":
                this.burgerCost = 6.00f;
                break;
            case "dcheese":
                this.burgerCost = 7.00f;
                break;
        }

    }



    public float addTopping(String topping){

        //System.out.println("This is the topping that is being added from the method => " + topping);

        if(topping1 == null){
            topping1 = topping;
        }
        if(topping1 != null && topping2 == null){
            topping2 = topping;
        }
        if(topping1 != null && topping2 != null){
            topping3 = topping;
        }


        if (topping == "ham") {
            burgerCost += 1;
            System.out.println("Added topping ham , new baseprice is => " + burgerCost );
        }else if(topping == "cheese"){
            burgerCost += 2;
            System.out.println("Added topping cheese , new baseprice is => " + burgerCost );
        }else{
            System.out.println("We only accept ham and cheese toppings currently.");
        }

        System.out.println("This is toppings 1 => " + topping1);
        System.out.println("This is toppings 2 => " + topping2);
        System.out.println("This is toppings 3 => " + topping3);

        return baseprice;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public float getBaseprice() {
        return baseprice;
    }

    public void setBaseprice(float baseprice) {
        this.baseprice = baseprice;
    }

    public void printBurger(){
        System.out.println("Its clearly a " + type + " burger");
    }

    public void printToppings(){
        System.out.println("This is the list of toppings");

        if(topping1 != null){
            System.out.println(topping1);
        }
        if(topping2 != null){
           System.out.println(topping2);
        }
        if(topping3 != null){
            System.out.println(topping3);
        }

    }

    public float getPrice(){ return burgerCost;}

}
