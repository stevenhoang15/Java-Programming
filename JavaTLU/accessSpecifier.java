public class accessSpecifier {
    public static void main(String[] args){
        Employee e = new Employee(1, "Kha", "HD", 5000);
        System.out.println(e.address);
        e.display();
    }
}

class Employee{
    private int id;
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    private String name;
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String address;
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    protected int balance;
    public Employee(int id, String name, String address, int balance) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.balance = balance;
    }
    public Employee() {
    }
    public int getBalance() {
        return balance;
    }
    public void setBalance(int balance) {
        this.balance = balance;
    }

    public void display(){
        System.out.println("Name = " + name);
        System.out.println("ID = " + id);
        System.out.println("Address = " + address);
        System.out.println("Balance = " + balance);
    }
}
