//Abstraction means hiding unnecessary implementation details and showing only the essential functionality to the user
//We can't create a object for abstract class 
// we must implement abstract  method in the abstract class which ever class is extending. 
abstract class Employee{
    abstract void calculateSalary();
    public void displayCompany(){
        System.out.println("Working at ABC company");
    }
}
class FullTimeEmployee extends Employee{
    void calculateSalary(){
        System.out.println("Salary: 50000");
    }
}
class Main{
    public static void main(String[] args) {
        FullTimeEmployee obj = new FullTimeEmployee();
        obj.calculateSalary();
        obj.displayCompany();
    }
}