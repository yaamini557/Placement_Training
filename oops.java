import java.util.Scanner;
class oops{
    String name;
    int age;
    long accNo;
    String branch;
    void bankAcc(){
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
        System.out.println("Account number: "+accNo);
        System.out.println("Branch: "+branch);
    }
    public static void main(String[] args){
        String name="Yaamini";
        System.out.println(name.charAt(2));
        Scanner sc=new Scanner(System.in);
        oops s1=new oops();
        System.out.println("Enter name: ");
        s1.name=sc.nextLine();
        System.out.println("Enter age: ");
        s1.age=sc.nextInt();
        System.out.println("Enter account number: ");
        s1.accNo=sc.nextLong();
        sc.nextLine();
        System.out.println("Enter branch: ");
        s1.branch=sc.nextLine();
        s1.bankAcc();
    }
    
    //employee 
}