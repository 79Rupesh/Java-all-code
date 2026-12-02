public class Rectangle_Area_Calculator {

    Rectangle_Area_Calculator(int length , int Breadth){
        int Area = length * Breadth;
        int Perimeter  = 2*(length+Breadth);

        System.out.println("Area : "+Area);
        System.out.println("Perimeter : "+ Perimeter);
    }

    public static void main(String[] args) {
        Rectangle_Area_Calculator R1 = new Rectangle_Area_Calculator(10,5);
    }

    
}
