public class mealOrder {

    private int totalCost;
    private int sideCost;
    burger aBurger;
    deluxeBurger aDeluxeBurger;
    drink aDrink;
    private String burgerType;

    public mealOrder(){

    System.out.println("You just ordered a normal meal.");
    burger aBurger = new burger();
    drink aDrink = new drink();

    }

    public mealOrder(String burgerType,String drinkType,String drinkSize){

        this.burgerType = burgerType;

        if(burgerType.equals("deluxe")){
            this.aDeluxeBurger = new deluxeBurger();
        }else{
            this.aBurger = new burger(burgerType);
        }

       this.aDrink = new drink(drinkType,drinkSize);

    }

    public void addSideItems(String type,int price){
        this.totalCost += price;
    }

    public void totalMealCost(){

        float totalCost = 0;

        if(burgerType.equals("deluxe")){
            totalCost+= aDeluxeBurger.getBurgerCost();
        }else{
            totalCost+=  aBurger.getBurgerCost();
        }

        totalCost+= aDrink.getDrinkCost();

        System.out.println("The total cost was =>" + totalCost);

    }

}
