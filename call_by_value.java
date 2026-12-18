class call_by_value {

    static void change(int x) {
        x = 100;
    }

    public static void main(String[] args) {
        int a = 10;

        change(a);

        System.out.println(a);
    }
}