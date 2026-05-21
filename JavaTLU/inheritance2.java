

public class inheritance2{
    public static void main(String [] args){
        Circle c = new Circle("tron", 3.14);
        c.displayDetails();

        Cube cu = new Cube("null", 5.6f, 9.88f);
        cu.displayDetails();
    }
}

class Shape{
    public void displayDetails(){
        System.out.println("This is shape");
    }
}

class TwoDShape extends Shape{
    private String name;

    public TwoDShape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public void displayDetails(){
        System.out.println("This is TwoDShape");
    }
}

class ThreeDShape extends Shape{
    private String name;

    public ThreeDShape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public void displayDetails(){
        System.out.println("This is ThreeDShape");
    }
}

class Circle extends TwoDShape{
    private double r;

    public Circle(String name, double r) {
        super(name);
        this.r = r;
    }

    public double getR() {
        return r;
    }

    public void setR(double r) {
        this.r = r;
    }

    @Override
    public void displayDetails(){
        System.out.println("This is Circle. The r = " + r);
    }
}

class Square extends TwoDShape{
    private float c;

    public Square(String name, float c) {
        super(name);
        this.c = c;
    }

    public float getC() {
        return c;
    }

    public void setC(float c) {
        this.c = c;
    }
    
    @Override
    public void displayDetails(){
        System.out.println("This is Square. The c = "+c);
    }
}

class Triangle extends TwoDShape{
    private float c;

    public Triangle(String name, float c) {
        super(name);
        this.c = c;
    }

    public float getC() {
        return c;
    }

    public void setC(float c) {
        this.c = c;
    }
    
    @Override
    public void displayDetails(){
        System.out.println("This is Triangle. The c = " + c);
    }
}

class Sphere extends ThreeDShape{
    private float r;
    public float getR() {
        return r;
    }
    public void setR(float r) {
        this.r = r;
    }
    private float h;
    public Sphere(String name, float r, float h) {
        super(name);
        this.r = r;
        this.h = h;
    }
    public float getH() {
        return h;
    }
    public void setH(float h) {
        this.h = h;
    }

    @Override
    public void displayDetails(){
        System.out.println("This is Sphere. The r = " + r + ".The h = " + h);
    }
}

class Cube extends ThreeDShape{
    private float c;
    public float getC() {
        return c;
    }
    public void setC(float c) {
        this.c = c;
    }
    private float h;
    public Cube(String name, float c, float h) {
        super(name);
        this.c = c;
        this.h = h;
    }
    public float getH() {
        return h;
    }
    public void setH(float h) {
        this.h = h;
    }

    @Override
    public void displayDetails(){
        System.out.println("This is Cube. The c = " + c + ".The h =" + h);
    }
}

class Tetrahedron extends ThreeDShape{
    private float c;
    public float getC() {
        return c;
    }
    public void setC(float c) {
        this.c = c;
    }
    private float h;
    public Tetrahedron(String name, float c, float h) {
        super(name);
        this.c = c;
        this.h = h;
    }
    public float getH() {
        return h;
    }
    public void setH(float h) {
        this.h = h;
    }
    
    public void displayDetails(){
        System.out.println("This is Tetraheron. The c = " + c + ".The h = " + h);
    }
}

