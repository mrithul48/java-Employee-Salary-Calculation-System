package employee;

public class Manager extends Employee {
    private double allowance;
    public Manager(String name,int id,double baseSalary,double allowance){

        super(name,id,baseSalary);
        this.allowance = allowance;
    }

    //override

    public double calculateSalary(){
        return baseSalary + allowance;
    }
    //override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("allowance :"+allowance);
        System.out.println("total salary :"+calculateSalary());
    }

}
