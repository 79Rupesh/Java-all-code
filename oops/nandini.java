public class nandini {


    nandini() {
        System.out.println("No Argument");
    }

    nandini(String name) {
        System.out.println("Name: " + name);
    }

    nandini(String name, int age) {
        System.out.println(name + " " + age);
    }

    public static void main(String[] args) {

        nandini s1 = new nandini();
        nandini s2 = new nandini("Rupesh");
        nandini s3 = new nandini("Rupesh", 18);
    }
}
    

