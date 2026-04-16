public class Item {

    //private String name;
    private String type;
    private float price;
    private String size;
    private float totalCost;
    private float basePrice;

    private int countToppings;
    private boolean disableToppingsCost = false;
    private int maxToppings = 3;
    private float burgerCost;



    public Item(){

    }

    public Item(String type,float price){
        this.type = type;
        this.basePrice = price;
    }

    public Item(String name,String type,float price,String size){

        //this.name = name;
        this.type = type;
        this.price = price;
        this.size = size;
        this.basePrice = price;

    }

    public void calculateCost(){}


    public void print(){
        System.out.println("Current type => " + type);
        System.out.println("Current price => " + price);
    }

}
