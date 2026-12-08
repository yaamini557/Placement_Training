class practice{
    public static void main(String[] args) {
        //update balance
        int balance=1000;
        System.out.println(balance);
        balance=1500;
        System.out.println(balance);

        //display 1,3,5 index values
        int mark[]= {87,90,89,76,98};
        System.out.printf("%d %d %d",mark[0],mark[2],mark[4]);

        //swapping
        int a=10;
        int b=20;
        int c;
        c=a;
        a=b;
        b=c;
        System.out.println(a);
        System.out.println(b);

        //total and avg
        int marks[] = {70,80,90,75,85};
        int total=0;
        for (int i = 0; i < marks.length; i++) {
            total+=mark[i];
        }
        float avg = total / mark.length;
        System.out.println(total);
        System.out.println(avg);
    }
}