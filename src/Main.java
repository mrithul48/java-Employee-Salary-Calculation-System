import employee.Engineer;
import employee.Manager;
import employee.Salesperson;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Manager manager = new Manager("Athul",1,10000,2000);
        Engineer engineer = new Engineer("arun",2,12000,3000);
        Salesperson salesperson = new Salesperson("arjun",3,8000,1000);

        manager.displayInfo();
        engineer.displayInfo();
        salesperson.displayInfo();
       }
}
