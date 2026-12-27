abstract class Employee{
    String name;
    int employeeID;
    double salary;
    Employee(String name,int employeeID){
        this.name=name;
        this.employeeID=employeeID;
    }
    abstract void calculateSalary();
    void displayDetails(){
        System.out.println("Name: "+name+"\nEmployee ID: "+employeeID);
    }
}
interface Bonus {
    double calculateBonus();
}
class FullTimeEmployee extends Employee implements Bonus {

    FullTimeEmployee(String name, int employeeId) {
        super(name, employeeId);
    }

    @Override
    void calculateSalary() {
        salary = 50000;
    }

    @Override
    public double calculateBonus() {
        return salary * 0.10;
    }

    @Override
    void displayDetails() {
        System.out.println("Employee: " + name);
        System.out.println("ID: " + employeeID);
        System.out.println("Type: Full Time");
        System.out.println("Salary: " + salary);
        System.out.println("Bonus: " + calculateBonus());
    }
}
class PartTimeEmployee extends Employee implements Bonus {

    PartTimeEmployee(String name, int employeeId) {
        super(name, employeeId);
    }

    @Override
    void calculateSalary() {
        salary = 20000;
    }

    @Override
    public double calculateBonus() {
        return salary * 0.10;
    }

    @Override
    void displayDetails() {
        System.out.println("Employee: " + name);
        System.out.println("ID: " + employeeID);
        System.out.println("Type: Part Time");
        System.out.println("Salary: " + salary);
        System.out.println("Bonus: " + calculateBonus());
    }
}
public class Main {

    public static void main(String[] args) {

        Employee e1 = new FullTimeEmployee("John", 101);
        Employee e2 = new PartTimeEmployee("Alex", 102);

        e1.calculateSalary();
        e2.calculateSalary();

        e1.displayDetails();

        System.out.println();

        e2.displayDetails();
    }
}
