public class Drink extends Item{

    private float price;
    private float basePrice;
    private float small = 0.5f;
    private float medium = 1.5f;
    private float large = 2;
    private String size;
    private String name;


    public Drink(){
        super("cola","drink",20.00f,"regular");
        this.basePrice = 20f;
        this.size = "regular";
    }

    public Drink(String name, String type, float price, String size) {
        super(name, type, price, size);

        if(size.equals("small")){
            price  += 0.5f;
        }else if(size.equals("medium")){
            price  += 1f;
        }else if(size.equals("large")){
            price  += 1.5f;
        }

    }

    public float getPrice(){
        return basePrice + price;
    }

    public void changeSize(String size){

        this.size = size;

        switch(size){
            case "small":
                price = basePrice + small;
                break;
            case "medium":
                price = basePrice + medium;
                break;
            case "large":
                price = basePrice + large;
                break;
        }

    }

    public void printDrink(){

        System.out.println("The drink name is " +  name);
        System.out.println("The drink size is " +  size);


    }

}
