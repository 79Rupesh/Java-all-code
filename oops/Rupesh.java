public class Rupesh {

    Rupesh(){
        System.out.println("no Argument");
    }
    Rupesh(String name){
        System.out.println("Name : "+ name);
    }
    Rupesh(String name , int age){
        System.out.println("Name : "+name);
        System.out.println("Age "+age);
    }
    public static void main(String[] args) {
        Rupesh R1 = new Rupesh();
        Rupesh R2 = new Rupesh("Rupesh");
        Rupesh R3 = new Rupesh("nandini",93);
    }
    
}
