import java.util.Scanner;
class input{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter your name:");
        String name= sc.nextLine();

        System.out.println("Enter your age:");
        int age= sc.nextInt();
        sc.nextLine();
        System.out.print("Enter your favourite movie:");
        String movie = sc.nextLine();

        System.out.print("Enter your favourite number:");
        double num= sc.nextDouble();

        System.out.println("Name: " +name);
        System.out.println("Age: " +age);
        System.out.println("Favourite Movie: " +movie);
        System.out.println("Favourite Number: " +num);

    sc.close();
    }
}