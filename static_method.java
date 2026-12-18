public class static_method{

    //METHOD OVERLOADING
    
    static int add(int a,int b){
        int sum=a+b;
        return sum;
    }
    
    static int product(int a,int b){
        int prod=a*b;
        return prod;
    }
    static double product(double a,double b){
        double prod=a*b;
        return prod;
    } 
    static int product(int a,int b,int c){
        return a*b*c;
    }
    public static void main(String[] args){
        int result= add(20,50);
        System.out.println("Sum: "+result);

        System.out.println("Product of 10,20: "+product(10,20));
        System.out.println("Product of 10,20,30: "+ product(10,20,30));
        System.out.println("Product of 10.304,20.756: "+product(10.304,20.756));

        //ACCESSING STATIC AND INSTANCE METHODS IN STAT_AND_INST
        stat_and_inst s1=new stat_and_inst();
        s1.display();
        s1.name="YOGA";
        s1.dept="ai&ds";
        s1.year=2;
        s1.stud_data();
    }
}

