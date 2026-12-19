public class Phone {
    private String brand;
    private int price;
    private String color;

    public void setName (String brand) {
        this.brand = brand;
    }

    public void setPrice(int price) {
        this.price = price;
    }
    public void setColor(String color) {
        this.color = color;
    }

    public String getName() {
        return this.brand;
    }

    public String getColor() {
        return this.color;
    }


}