public class drink {

    private String type;
    private String size;
    private float price;

    public drink(){
        System.out.println("You just ordered a regular small cola drink");
        this.type = "regular cola";
        this.price = 1_00F;
    }

    public drink(String type,String size){

        switch(size) {
            case "medium":
                this.price = 15.00f;
                break;
            case "large":
                this.price = 20.00f;
                break;
            default:
                this.price = 10.00f;
        }

    }


    public void setType(String type) {
        this.type = type;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public String getType() {
        return type;
    }

    public String getSize() {
        return size;
    }

    public float getPrice() {
        return price;
    }


    public float getDrinkCost(){
        return price;
    }



}
