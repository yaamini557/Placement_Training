import java.util.Scanner;
class decision_making{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your birth date:");
        int date = sc.nextInt();

        // if and if-else
        if (date<15){
            System.out.println("you've born in First half of the month");}
        else{
            System.out.println("you've born in second half of the month");}
        
        //nested if
        if(date < 32){
            if(date <15){
            System.out.println("you've born in First half of the month");}
            else{
                System.out.println("you've born in second half of the month");}
            }
        else{
            System.out.println("Invalid date");}

        // else if 1. grade
        System.out.print("Enter your mark:");
        int mark = sc.nextInt();
        if(mark>=90 && mark <=100){
            System.out.println("GRADE A");}
        else if(mark>=80 && mark <90){
            System.out.println("GRADE B");}
        else if(mark>=70 && mark <80) {
            System.out.println("GRADE C");}
        else if(mark>=60 && mark <70 ){
            System.out.println("GRADE D");}
        else if(mark<60 && mark>=0){
            System.out.println("GRADE E");}
        else{
            System.out.println("INVALID");}

        // 2.electricity bill
        System.out.print("Enter units:");
        int units = sc.nextInt();
        double bill=0;
        if(units<=0){
            System.out.println("invalid unit");}
        else if(units<=100){
            bill=units*1.5;}
        else if(units<=200){
            bill=units*2.5;}
        else if(units<=300){
            bill=units*4;}
        else {
            bill=units*5;}
        System.out.println("Bill amount "+bill);

        //switch - days
        System.out.print("Enter number:");
        int n= sc.nextInt();
        switch(n){
            case 1:
                System.out.println("Sunday");
                break;
            case 2:
                System.out.println("Monday");
                break;
            case 3:
                System.out.println("Tuesday");
                break;
            case 4:
                System.out.println("Wednesday");
                break;
            case 5:
                System.out.println("Thursday");
                break;
            case 6:
                System.out.println("Friday");
                break;
            case 7:
                System.out.println("Saturday");
                break;
            default:
                System.out.println("invalid");
        }

        //ternary operstor
        System.out.print("Enter number to find a day: ");
        int num= sc.nextInt();
        String ans = (num%2==0)? "even" : "odd"; 
        System.out.print("Number is "+ans);

    sc.close();
    }
}




