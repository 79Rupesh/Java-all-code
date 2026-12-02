// Create an Employee class with name, basicSalary and bonus. Calculate and display total salary.
// Sample Input:
// Name = Amit
// Basic Salary = 25000 
//  Bonus = 5000

//  Sample Output:
// Employee: Amit
// Total Salary: 30000


public class Employee {

    Employee(String name , int Basic_Salary , int bonus){

        int total_salary = Basic_Salary+bonus;
        System.out.println("Employee : "+name);
        System.out.println("Total Salary : "+ total_salary);

    }

    public static void main(String[] args) {
        Employee E1 = new Employee("Amit", 3430, 4340);
    }
    
}
