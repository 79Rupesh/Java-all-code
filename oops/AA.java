public class AA {

    String name;
    int age;

    AA(String n, int a) {
        name = n;
        age = a;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {

        AA s1 = new AA("Rupesh", 18);
        AA s2 = new AA("Amit", 20);

        s1.display();
        s2.display();
    }
}