class a {

    int first() {
        int a = 10;

        return a;
    }

    int second() {
        int b = 23;
        return b;
    }

    void result() {

        int c = first() + second();

        System.out.println(c);
    }

    public static void main(String[] args) {

        a s1 = new a();

        s1.result();
    }
}