package MiniHackathon1;

import java.util.ArrayList;
import java.util.function.*;
class EmployeeDetail {
    private int id;
    private String name;
    private double salary;

    public EmployeeDetail(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public double getSalary(){
        return salary;
    }

    public void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Salary: " + salary);
    }
}
public class Employee {
    public static void main(String [] args){
        ArrayList<EmployeeDetail>emp= new ArrayList<>();
        emp.add(new EmployeeDetail(1, "Hemant", 50000));
        emp.add(new EmployeeDetail(2, "Rahul", 35000));
        emp.add(new EmployeeDetail(3, "Aman", 60000));
        emp.add(new EmployeeDetail(4, "Priya", 45000));
        emp.add(new EmployeeDetail(5, "Rohit", 30000));
        //to filter
        Predicate<EmployeeDetail>highSalary= e-> e.getSalary()>40000;
        System.out.println("Employees with salary greater than 40000:");
        emp.stream().filter(highSalary).forEach(EmployeeDetail::display);

         // to convert name to upper case
        Function<String,String> nameUpper= name-> name.toUpperCase();
        System.out.println("\nUppercase Employee Names:");
        emp.stream().map(e1 -> nameUpper.apply(e1.getName())).forEach(System.out::println);


        //to display employee details
        Consumer<EmployeeDetail> displayEmp = e->e.display();
        System.out.println("\nAll Employee Details:");
        emp.forEach(displayEmp);

        //default employee name
        Supplier<String>defaultName= ()->"Unknown Employee";
        System.out.println("Default employee name: "+ defaultName.get());

        //display all employee name using method reference
        System.out.println("Employee Names:");
        emp.stream().map(EmployeeDetail::getName).forEach(System.out::println);

    }

}
