public class MealOrder {

    private int totalCost;
    private int sideCost;
    private Burger aBurger;
    private Drink aDrink;

    public MealOrder(){

    aBurger = new Burger();
    aDrink = new Drink();


    }

    public MealOrder(String burgerType,String drinkType,String drinkSize){

        aBurger = new Burger(burgerType,500);
        aDrink = new Drink(drinkType,"drink",10,drinkType);


    }

    public MealOrder(String drinkType,String drinkSize){

        aBurger = new DeluxeBurger();
        aDrink = new Drink(drinkType,"drink",10,drinkType);

    }

    public void addSideItems(String type,int price){
        this.totalCost += price;
    }

    public void totalMealCost(){

        float totalCost = 0;

        totalCost = aBurger.getPrice() + aDrink.getPrice();
        System.out.println("-*".repeat(30));
        System.out.println("The burger cost is " + aBurger.getPrice());
        System.out.println("-".repeat(30));
        System.out.println("The drink cost was => " + aDrink.getPrice());
        System.out.println("-".repeat(30));
        System.out.println("-".repeat(30));
        System.out.println("The total cost was => " + totalCost);
        System.out.println("-*".repeat(30));


    }

    public float getBurgerCost(){return aBurger.getPrice();}

    public void changeDrinkSize(String size){
        aDrink.changeSize(size);
    }

    public void addTopping(String topping){
        aBurger.addTopping(topping);
    }


    public void getToppingsList(){
        aBurger.printToppings();
    }




}
