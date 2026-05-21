public class inheritance4 {
    public static void main (String [] args){
        Poodle p = new Poodle(3, 90);
        p.displayDetails();
        p.bark();

        GermanShepherd g = new GermanShepherd(7, 8);
        g.displayDetails();
    }
}

class Mammal{
    protected int eyeColor;

    public Mammal(int eyeColor) {
        this.eyeColor = eyeColor;
    }

    public int getEyeColor() {
        return eyeColor;
    }

    public void setEyeColor(int eyeColor) {
        this.eyeColor = eyeColor;
    }

    public void displayDetails(){
        System.out.println("Eyecolor = " + eyeColor);
    }
}

class Dog extends Mammal{
    protected int barkFrequency;

    public Dog(int eyeColor, int barkFrequency) {
        super(eyeColor);
        this.barkFrequency = barkFrequency;
    }

    public int getBarkFrequency() {
        return barkFrequency;
    }

    public void setBarkFrequency(int barkFrequency) {
        this.barkFrequency = barkFrequency;
    }
    
    public void bark(){
        System.out.println("Barkkkkkk");
    }

    public void displayDetails(){
        System.out.println("This is Dog. The eyeColor is " + eyeColor + ".The barkFrequency is " + barkFrequency);
    }
}

class Cat extends Mammal{
    protected int meowFrequency;

    public Cat(int eyeColor, int meowFrequency) {
        super(eyeColor);
        this.meowFrequency = meowFrequency;
    }

    public int getMeowFrequency() {
        return meowFrequency;
    }

    public void setMeowFrequency(int meowFrequency) {
        this.meowFrequency = meowFrequency;
    }

    public void meow(){
        System.out.println("Meowwwww");
    }

    public void displayDetails(){
        System.out.println("This is Cat. The eyeColor is " + eyeColor + ".The meowFrequency is " + meowFrequency);
    }
}

class GermanShepherd extends Dog{
    public GermanShepherd(int eyeColor, int barkFrequency) {
        super(eyeColor, barkFrequency);
    }

    public void isGerman(){
        System.out.println("This is German dog");
    }

    public void displayDetails(){
        System.out.println("This is GermanShepherd. The eyeColor is " + eyeColor + ".The barkFrequency is " + barkFrequency);
    }
   
}

class Poodle extends Dog{
    public Poodle(int eyeColor, int barkFrequency) {
        super(eyeColor, barkFrequency);
    }
    
    public void displayDetails(){
        System.out.println("This is Poodle. The eyeColor is " + eyeColor + ".The barkFrequency is " + barkFrequency);
    }
}