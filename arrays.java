import java.util.*;
class arrays{
    public static void main(String args[]){
        //declaration and initialization
        int nums[]={10,20,30};
        //update 1st element
        nums[0]=40;
        System.out.println(nums[0]);
        System.out.println();

        //declaration
        int[] numbs= new int[2];//creates an arrays with default value 0 when declared 
        numbs[1]=506;
        System.out.println(numbs[0]);//since no value is initialized for index 0, but has been declared initially with size 2, it returns 0 
        System.out.println(numbs[1]);

        //declaring diff arrays with diff datatypes and observe default values
        System.out.println("DEFAULT VALUE CHECK");
        int n1[]=new int[2];
        long n2[]=new long[2];
        byte n3[]=new byte[2];
        short n4[]=new short[2];
        float n5[]=new float[2];
        double n6[]=new double[2];
        String names[]=new String[2];
        boolean b[]=new boolean[2];
        char c[]=new char[2];
        System.out.println(n1[0]);
        System.out.println(n2[0]);
        System.out.println(n3[0]);
        System.out.println(n4[0]);
        System.out.println(n5[0]);
        System.out.println(n6[0]);
        System.out.println(names[0]);
        System.out.println(b[0]);
        System.out.println(c[0]);

        //create , initialize and display 2nd element in an array
        String student_name[]=new String[4];
        student_name[0]="Divya";
        student_name[1]="Priya";
        student_name[2]="Ramya";
        student_name[3]="Kavya";
        System.out.println("DISPLAYING 2ND ELEMENT");
        System.out.println(student_name[1]);
        System.out.println("DISPLAYING ELEMENTS USING Arrays.toString()");
        System.out.println(Arrays.toString(student_name)); // display all elements

        //printing elements using for loop
        System.out.println("DISPLAYING ELEMENTS USING FOR LOOP");
        for(int i=0;i<student_name.length;i++){ 
            System.out.println(student_name[i]);
        }

        //printing elements using while loop
        System.out.println("DISPLAYING ELEMENTS USING WHILE LOOP");
        int j=0;
        while(j<student_name.length){
            System.out.println(student_name[j]);
            j++;
        }

        // enhanced for loop 
        System.out.println("DISPLAYING ELEMENTS USING ENHANCED FOR LOOP");
        int[] marks={67,89,76,87,89,65,43};
        for(int m:marks){
            System.out.println(m);
        }

        // INPUT ARRAY VALUES FROM USER AND DISPLAY IT
        System.out.println("INPUT ARRAY VALUES FROM USER AND DISPLAY IT");
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size: ");
        int size =sc.nextInt();
        int[] arr=new int[size];
        System.out.println("Enter "+size+" array elements: ");
        for(int i=0; i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("\nThe array elements are : ");
        for(int i=0; i<size;i++){
            System.out.println(arr[i]);}

        //ARRAY INDEX OUT OF BOUND ERROR
        System.out.println("ARRAY INDEX OUT OF BOUND ERROR");
        System.out.println(student_name[5]);//array index out of bound

        
    }
}