import java.util.Scanner;
class Employee {
    protected int empid;
    private String ename;
    protected double basic;

    Employee(int id, String name, double basic) {
        empid = id;
        ename = name;
        this.basic = basic;
    }

    public double earnings() {
        double da = 0.80 * basic;
        double hra = 0.15 * basic;
        return basic + da + hra;
    }
}
class Sales extends Employee {

    Sales(int id, String name, double basic) {
        super(id, name, basic);
    }
    public double tallowance() {
        return 0.05 * earnings();
    }
    void display() {
        System.out.println("The emp id of the employee is " + empid);
        System.out.println("The total earning is " + earnings());
    }
}
public class TestSales {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the employee id and employee name:");
        int id = sc.nextInt();
        String name = sc.next();

        System.out.println("Enter the basic salary:");
        double basic = sc.nextDouble();

        Sales s = new Sales(id, name, basic);
        s.display();

        sc.close();
    }
}

