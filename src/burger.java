public class burger {

    private String type;
    private int size;
    private float baseprice;
    private int countToppings;
    private float burgerCost;
    private int maxToppings = 3;
    private boolean disableToppingsCost = false;

    public burger(){
    this.type = "regular";
    this.size = 0;
    this.baseprice = 2.50F;

    }

    public burger(String type){

        this.type = type;
        this.baseprice = baseprice;

        switch(type){
            case "cheese":
                this.baseprice = 3.00F;
                break;
            case "ham":
                this.baseprice = 3.50F;
                break;
            case "dcheese":
                this.baseprice = 5.00F;
                break;
        }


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


    public void addTopping(String type){

        if(disableToppingsCost){
            if(countToppings <= maxToppings){

                switch(type){
                    case "sauce":
                        countToppings++;
                        break;
                    case "veg":
                        countToppings++;
                        break;
                    case "egg":
                        countToppings++;
                        break;
                    default:
                        System.out.println("We only serve sauce veg or egg toppings.");
                }

            }else{
                System.out.println("Max amounts of toppings reached");
            }
        }else{
            if(countToppings <= maxToppings){

                switch(type){
                    case "sauce":
                        this.burgerCost += 3;
                        countToppings++;
                        break;
                    case "veg":
                        this.burgerCost += 1;
                        countToppings++;
                        break;
                    case "egg":
                        this.burgerCost += 3;
                        countToppings++;
                        break;
                    default:
                        System.out.println("We only serve sauce veg or egg toppings.");
                }

            }else{
                System.out.println("Max amounts of toppings reached");
            }
        }

    }

    public void printBurger(){
        System.out.println("Its clearly a " + type + " burger");
    }

    public float getBurgerCost(){
        return baseprice+burgerCost;
    }

}
