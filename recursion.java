public class recursion {
    //DISPLAY RECURSION
    /*static void display(int n){
        if(n==0){
            return;
        }
        System.out.print(n+" ");
        display(n-1);
    }
    public static void main(String[] args){
        display(7);
    }

    // FACTORIAL
    static long fact(int a){
        if(a==0 || a==1){
            return 1;
        }
        return a*fact(a-1);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a= sc.nextInt();
        System.out.print("Factorial of " +a+":" +fact(a));
    }


    //FIBONACCI SERIES AND SUM
    static int fibo(int n){
        if(n==0||n==1)  return n;
        else  return fibo(n-1)+fibo(n-2);
        }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a= sc.nextInt();
        int sum=0;
        System.out.println("Fibonacci series");
        for (int i = 0; i < a; i++) {
            int n=fibo(i);
            sum+=n;
            System.out.print(n+ " ");
        }System.out.println("Sum: "+sum);
    }

    //SUM OF DIGITS USING RECURSION
    static int sumOfDigits(int n){
        if(n==0){
            return 0;
        }else{
            return (n%10)+sumOfDigits(n/10);
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n= sc.nextInt();
        System.out.println("Sum of "+n+" : "+sumOfDigits(n));
    }   */

   static int calculateArea(int l,int b){
        return l*b;
   }
   static double calculateArea(double r){
        return 3.14*r*r;
   }
   static int calculateArea(int a){
        return a*a;
   }

   public static void main(String[] args) {
        System.out.println("Area of circle: "+calculateArea(3.5));
        System.out.println("Area of circle: "+calculateArea(5));
        System.out.println("Area of circle: "+calculateArea(3,5));
   }
}
