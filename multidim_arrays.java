import java.util.Scanner;
class multidim_arrays{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        //LARGEST AND SECOND LARGEST IN 2D ARRAY
        System.out.println("Enter number of rows and columns: ");
        int rows=sc.nextInt(),cols=sc.nextInt();
        int arr[][]= new int[rows][cols];
        System.out.println("Enter 2D array elements: ");
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        int max1=arr[0][0];
        int max2=arr[0][0];
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                if (arr[i][j]>max1){
                    max2=max1;
                    max1=arr[i][j];   
                }else if(arr[i][j]>max2){
                    max2=arr[i][j];
                }
            }
        }
        System.out.println("The largest element is "+max1);
        System.out.println("The 2nd largest element is "+max2);


    }
}