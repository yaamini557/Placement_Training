import java.util.Scanner;
public class loops{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        //while print hello world 5 times
        int i=1;
        while(i<6){
            System.out.println("Hello World");
            i++;
        }

                //print even numbers from 1-20 using while
        int n=1;
        while(n<21){
            if(n%2==0){
                System.out.print(n+" ");
            }n++;
        }

                //sum of first 5 natural numbers
        int a=1, sum=0;
        while(a<6){
            sum+=a;
            a++;
        }
        System.out.println("\nSum of first five natural numbers: "+sum);

                // multiplication table of 7
        int x=1;
        while (x<11){
            System.out.println(x+"x7="+x*7);
            x++;
        }

        //do-while print 1-5
        int b=1;
        do { 
            System.out.println(b);
            b++;
        } while (b<=5);

                // sum of first 5 natural no's
        int c=1;
        int s=0;
        do{ 
            s+=c;
            c++;
        } while (c<=5);
        System.out.println(s);

                //settings menu
        int choice;
        do { 
            System.out.println("settimgs");
            System.out.println("1.about");
            System.out.println("2.profile");
            System.out.println("3.wallpaper");
            System.out.println("4.exit");
            System.out.println("Enter choice: ");
            choice=sc.nextInt();
            sc.nextLine();
        }while (choice!=4 );
        System.out.println("exited successfully");

    //for loop factorial
    int d=1, fact=1;
    for(d=1;d<=5;d++){
        fact*=d;
    }
    System.out.println("Factorial of 5 is " +fact);

            // output - NESTED FOR
    System.out.println("output");
    for(int e=0;e<3;e++){
        for(int j=0;j<3;j++){
            if(e==j) break;
            
            System.out.print(e+""+j+" ");
        }
    }

            //print no's from 1 to 30 by skipping the numbers that are divisible by 5
    System.out.print("\n");
    for(int g=1;g<=30;g++){
        if(g%5==0) continue;
        System.out.print(g+" ");
    }    

    //NESTED FOR
    for(int p=0;s<=3;s++){
        for(int q=1;q<=3;q++){
            System.out.print(q+" ");
        }System.out.println();
    }
    }
}