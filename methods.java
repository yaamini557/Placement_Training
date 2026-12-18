class methods{
    //STATIC METHOD ACCESSING INSTANCE VARIABLE 
    String name;
    int roll_no;
    int mark;
    static void student(methods s){
        System.out.println(s.name);
        System.out.println(s.roll_no);
        System.out.println(s.mark);
    }
    public static void main(String[] args) {
        methods s1=new methods();
        s1.name="divya";
        s1.roll_no=56;
        student(s1);
    }


   //FIND ODD OR EVEN IN STATIC METHOD
   static String even_odd(int a){
        if(a%2==0) return "even";
        else return "odd";
   }
   public static void main(String[] args) {
       String ans=even_odd(23);
       System.out.println("The number is "+ans);
   }


   //ADD,SUB,MUL,DIV
    static float add(float a,float b){
        return a+b;  
    }
    static int sub(int a,int b){
        return a-b;
    }
    static double prod(int a,int b){
        return a*b;
    }
    static long div(long a,long b){
        return a/b;
    }
    public static void main(String[] args) {
       System.out.println("addition: "+add(10.65f,30.76f));
       System.out.println("subtraction: "+sub(3423,6754));
       System.out.println("product: "+prod(45,30));
       System.out.println("quotient: "+div(1045323,307567));
    }


}