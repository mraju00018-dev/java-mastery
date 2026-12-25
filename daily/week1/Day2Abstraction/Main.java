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