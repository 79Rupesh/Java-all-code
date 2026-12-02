public class calculator {

    void add(int a,int b){
        int result = a+b;
        System.out.println(result);
    }
    public static void main(String[] args) {
        calculator c1 = new calculator();
        c1.add(12, 23);
    }
}
