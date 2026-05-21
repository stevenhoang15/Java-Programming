public class labOppMethod {
    public static void main(String[] args){
        Person p = new Person("KHA");
        Employee e = new Employee("Bin", 5000);
        Student s = new Student("Long", "Hai Duong");
        p.printDetails();
        e.printDetails();
        s.printDetails();
    }
}
    
class Person{
    protected String name;
    
    public Person(String name) {
        this.name = name;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public void printDetails(){
            System.out.println("Name = " + name);
        }
    }
    
    class Employee extends Person{
        private int salary;
    
        public Employee(String name, int salary) {
            super(name);
            this.salary = salary;
        }
    
        public int getSalary() {
            return salary;
        }
    
        public void setSalary(int salary) {
            this.salary = salary;
        }
    
        @Override
        public void printDetails(){
            System.out.println("Name = " + super.name);
            System.out.println("Salary = " + salary);
        }
    }
    
    class Student extends Person{
        private String address;
    
        public Student(String name, String address) {
            super(name);
            this.address = address;
        }
    
        public String getAddress() {
            return address;
        }
    
        public void setAddress(String address) {
            this.address = address;
        }
        
        @Override
        public void printDetails(){
            System.out.println("Name = " + super.name);
            System.out.println("Address = " + address);
        }
    }
