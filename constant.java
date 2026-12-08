class constant{
    public static void main(String[] args) {
        final float pi=3.14f;
        int radius=6;
        double area= pi*radius*radius;
        System.out.println(area);
        
        final int max_mark=100;
        max_mark=90;
        System.out.println(max_mark);
    }
}
// Since max_mark is a constant it cannot be changed

