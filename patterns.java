import java.util.Scanner;
class patterns{
    public static void main(String[] args) {
        //stars in diamond shape
        int n = 4;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print("  ");
            }
            for(int k=1;k<=2*i-1;k++){
                System.out.print("* ");
            }System.out.println();
        }
        for(int i=3;i>=1;i--){
            for(int j=1;j<=n-i;j++){
                System.out.print("  ");
            }
            for(int k=1;k<=2*i-1;k++){
                System.out.print("* ");
            }
        System.out.println();   
        }System.out.println();  

        //print stars in butterfly format
        //upper half
        for(int i=1;i<=n;i++){
            //left stars
            for(int j=1;j<=i;j++){
                System.out.print("* ");}
            //spaces
            for(int k=1;k<=2*(n-i);k++){
                System.out.print("  ");}
            //right stars
            for(int l=1;l<=i;l++){
                System.out.print("* ");}
            System.out.println();
        }
        //lower half
        for(int i=n-1;i>0;i--){
            //left stars
            for(int j=1;j<=i;j++){
                System.out.print("* ");}
            //spaces
            for(int k=1;k<=2*(n-i);k++){
                System.out.print("  ");}
            //right stars
            for(int l=1;l<=i;l++){
                System.out.print("* ");}
            System.out.println();
        }

        //prime numbers
        Scanner sc=new Scanner(System.in);
        int i;
        System.out.print("enter a number:");
        int num=sc.nextInt();
        sc.nextLine();
        if(num<=1){
            System.out.println("Not a prime number");
        }
        else{
            for(i=2;i<=num/2;i++){
                if(num%i==0){
                    System.out.println("Not a prime number");
                break;}}
            if(i>num/2)
                System.out.println("Prime number");
        }

        //armstrong number
        System.out.println("Enter a number : ");
        int number= sc.nextInt();
        int e=number, digit,count=0,sum=0;
        int no=number;
        while(e!=0){
            e/=10;
            count++;
        }
        while(no!=0){
            digit=no%10;
            sum+=Math.pow(digit,count);
            no/=10;
        }
        if(sum!=number|| number <0){
            System.out.println("it is not an armstrong number");
        }
        else{
            System.out.println("it is an armstrong number");
        }}
    }      






