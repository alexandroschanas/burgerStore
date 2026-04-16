import java.math.BigDecimal;

public class DeluxeBurger extends Burger{

    private int maxTopping = 5;
    private float baseprice;
    private boolean disableToppingsCost = true;
    private float burgerCost = 0;
    private String topping1;
    private String topping2;
    private String topping3;
    private String topping4;
    private String topping5;
    private int price = 20;



    public DeluxeBurger(){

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

            System.out.println("Added topping ham , new baseprice is => " + burgerCost );
        }else if(topping == "cheese"){

            System.out.println("Added topping cheese , new baseprice is => " + burgerCost );
        }else{
            System.out.println("We only accept ham and cheese toppings currently.");
        }

        System.out.println("This is toppings 1 => " + topping1);
        System.out.println("This is toppings 2 => " + topping2);
        System.out.println("This is toppings 3 => " + topping3);
        System.out.println("This is toppings 4 => " + topping4);
        System.out.println("This is toppings 5 => " + topping5);

        return baseprice;
    }

    public float getPrice(){
        return price;
    }



}
