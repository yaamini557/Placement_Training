class arithmetic_operators{
    public static void main(String[] args) {
        //arithmetic
        int a = 10;
        int b = 20;
        int sum=a+b;
        int diff=a-b;
        System.out.printf("add:%d\nsub:%d\nmul:%d\ndiv:%d\nmod:%d\n",sum,diff,a*b,a/b,a%b); 

        //relational
        System.out.println("a>b:" + (a>b));
        System.out.println(a<b);
        System.out.println(a==b);
        System.out.println(a!=b);
        System.out.println(a<=b);
        System.out.println(a>=b); 

        //logical
        System.out.println(a>b && a!=b);
        System.out.println(a>b || a!=b);
        System.out.println(!(a>b));

        //assignment
        a+=4;
        System.out.println(a);
        System.out.println(b-=3);
        a*=2;
        System.out.println(a);
        b/=3;
        System.out.println(b);
        a%=2;
        System.out.println(a);
        
        //unary
        System.out.println(++b);
        System.out.println(++a);
        System.out.println(a++);
        System.out.println(b--);
        System.out.println(-b);
        boolean c=true;
        System.out.println(!c);

        int x=10;
        int y=++x;
        System.out.println(x);
        System.out.println(y);
        x=10;
        y=x++;
        System.out.println(x);
        System.out.println(y);

        x=10;
        y=--x;
        System.out.println(x);
        System.out.println(y);
        x=10;
        y=x--;
        System.out.println(x);
        System.out.println(y);
    }
}
