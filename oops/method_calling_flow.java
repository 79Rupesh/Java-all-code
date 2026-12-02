class method_calling_flow {

    void first() {
        System.out.println("first method");
        second();
        System.out.println("method end");
    }

    void second() {
        System.out.println("second method");
    }

    public static void main(String[] args) {
        method_calling_flow m1 = new method_calling_flow();
        m1.first();
    }
}