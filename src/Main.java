//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

    MealOrder aMealOrder = new MealOrder("cola","large");

    aMealOrder.totalMealCost();
    aMealOrder.changeDrinkSize("small");
    aMealOrder.addTopping("cheese");
    aMealOrder.addTopping("ham");
    aMealOrder.addTopping("fish");
    aMealOrder.addTopping("fish");
    aMealOrder.addTopping("fish");
    aMealOrder.totalMealCost();
    aMealOrder.getToppingsList();

    }
}