package employee;

public class Employee {

    protected String name;
    protected int id;
    protected double baseSalary;

    public Employee(String name,int id,double baseSalary){
       this.name = name;
       this.id = id;
       this.baseSalary = baseSalary;
    }

    public double calculateSalary(){
        return baseSalary;
    }

    public void displayInfo(){
        System.out.println("name :"+name);
        System.out.println("id :"+id);
        System.out.println("salary :"+baseSalary);
    }
}
