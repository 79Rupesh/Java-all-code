public class Student {
    String name;
    int age;
    
    Student(String a , int n){
        name = a;
        age = n;
    }

    void display(){
        System.out.println("Name : "+name);
        System.out.println("Age : "+ age);
    }

    public static void main(String[] args) {
        Student s1=new Student("Rupesh", 4);
        Student s2=new Student("AASU", 44);

        s1.display();
        s2.display();

    }

}
