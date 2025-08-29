package employee;

public class Salesperson extends Employee {
    double allowance;
    public Salesperson(String name,int id,double baseSalary,double allowance){
        super(name, id, baseSalary);
        this.allowance =allowance;
    }
    public double calculateSalary(){
        return baseSalary + allowance;
    }
    public void displayInfo(){
        super.displayInfo();
        System.out.println("allowance :"+allowance);
        System.out.println("total salary :"+calculateSalary());
    }
}
