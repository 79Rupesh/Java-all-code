// public class Car {

//    void Display(String brand , String model , int price){

//         System.out.println("brand : "+ brand);
//         System.out.println("Model : "+model);
//         System.out.println("price : "+price);

//     }

//     public static void main(String[] args) {
//         Car s1 = new Car();
//         Car s2 = new Car();

//         s1.Display("Tata", " Nexon", 4955);

//         System.out.println();
//         s2.Display("Dhar", "sgf", 543);
//     }
    
// }






public class Car {


    Car(String brand,String model,int price){
        System.out.println("Brand : "+brand);
        System.out.println("Model : "+ model);
        System.out.println("price : "+ price);
    }

    public static void main(String[] args) {
        Car C1 = new Car("Tata", "nexon", 43435);
    }
}