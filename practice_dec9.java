import java.util.Scanner;
class practice_dec9{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);

        //positive or negative

        System.out.println("Enter a number:");
        int num= s.nextInt();
        if (num >=0){
            System.out.println(num +" is positive");}
        else {
            System.out.println(num +" is negative");
        } 
    
        //odd or even

        if (num%2==0){
            System.out.println(num +" is even");}
        else {
            System.out.println(num +" is odd");
        }

        //largest of 2 numbers
        System.out.println("enter 'a':");
        int a = s.nextInt();
        System.out.println("enter 'b':");
        int b =s.nextInt();
        System.out.println("largest value is:");
        if (a>b){
            System.out.println(a);}
        else {
            System.out.println(b);
        }
      
        //eligible to vote
        System.out.println("enter age :");
        int age =s.nextInt();
        s.nextLine();
        System.out.println("enter citizenship status: ");
        String status = s.nextLine();
        
        if(age>=18){
            if(status.equalsIgnoreCase("Indian")){
                System.out.println("Eligible to vote");
            }
            else{
                System.out.println("not Eligible to vote");
            }
        }
        else{
            System.out.println("not Eligible to vote");
        }

        //largest of 3 numbers
        System.out.println("enter first number: ");
        int n1 = s.nextInt();
        System.out.println("enter second number:");
        int n2 =s.nextInt();
        System.out.println("enter third number:");
        int n3 =s.nextInt();
        System.out.println("largest value is: ");
        if(n1>n2 && n1>n3){
            System.out.println(n1);}
        else{
            if (n2>n3){
                System.out.println(n2);}
            else{
                System.out.println(n3);}
        }

        //leap year or not
        System.out.println("enter a year: ");
        int yr = s.nextInt();
        if((yr%4==0 && yr%100!=0) || yr%400==0){
            System.out.println("leap year");}
        else{
            System.out.println("not leap year");}

        //display discount amount and final bill
        System.out.print("enter purchase amount: ");
        double amt = s.nextDouble();
        System.out.print("enter membership type(premium/regular): ");
        String membership =s.nextLine();
        s.nextLine();
        double disc_amt;
        if(amt>=5000){
            if(membership.equals("premium")){
                disc_amt=(amt*20/100);}
            else{
                disc_amt=(amt*10/100);}
        }
        else{
            if (amt>=2000){
                disc_amt=(amt*5/100);}
            else{
                disc_amt=0;
            }
        } 
        double bill_amt = amt-disc_amt;    
        System.out.println("discounted amount: "+disc_amt);
        System.out.println("final bill amount: "+bill_amt);
        }
        }