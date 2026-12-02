// Create a program using a class Student to store and display student details.

public class S1{
    void display(String name , int Age,String course){

        System.out.println("Name : "+name);
        System.out.println("Age : ");
        System.out.println("Course : "+course);
        
    }

    public static void main(String[] args) {
        S1 R = new S1();
        R.display("Rupesh", 10, "BCA");
    }
}