public class javaLabOPP1{
    public static void main(String[] args){
        Person p = new Person();
        p.inputDetails("Kha", "Hai Duong", 22);
        p.displayDetails();
        System.out.println("-------------------------------");
        Person p1 = new Person("Kiet", "Binh Giang", 16);
        p1.displayDetails();
    }
}

class Person{
    private String name;
    private String address;
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    private int age;

    public Person() {
    }

    public Person(String name, String address, int age) {
        this.name = name;
        this.address = address;
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void inputDetails(String name, String address, int age) {
        this.name = name;
        this.address = address;
        this.age = age;
    }

    public void displayDetails(){
        System.out.println("Name:" + name);
        System.out.println("Age:" + age);
        System.out.println("Addresss:"+ address);
    }
}