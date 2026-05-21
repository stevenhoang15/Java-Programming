public class oppConstructor {
    public static void main(String[] args){
        Car c1 = new Car();
        Car c2 = new Car(999.88f, "Green", "Sedan");
        c1.displayDetails();
        c2.displayDetails();
    }
}

class Car{
    public Car() {
    } 

    private float price;
    private String color;
    private String type;

    public Car(float price, String color, String type) {
        this.price = price;
        this.color = color;
        this.type = type;
    }

    public void displayDetails(){
        System.out.println("Price:" + price);
        System.out.println("Type:" + type);
        System.out.println("Color:" + color);
    }
}