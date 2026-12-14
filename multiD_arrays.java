import java.util.*;
class multiD_arrays{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

    // Declare and initialize
         int[][] arr={{10,20,30},{40,50,60},{70,80,90}};
        System.out.println(arr[1][2]);

        // declare with size and then initialize
        int n[][]=new int[3][4];
        n[0][0]=78;
        n[1][1]=34;
        n[2][2]=67;
        System.out.println(Arrays.deepToString(n));
        System.out.println();

        // 2d arrays
        System.out.println("Enter no. of rows and columns:");
        int num[][]=new int[sc.nextInt()][sc.nextInt()];
        System.out.print("Enter array elements:");
        for(int i=0;i<num.length;i++){
            for(int j=0;j<arr[i].length;j++){
                num[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<num.length;i++){
            for(int j=0;j<num[i].length;j++){
                System.out.print(num[i][j]+" ");}
                System.out.println();}
        System.out.print(Arrays.deepToString(num));//prints in a single line with []
        System.out.println();

        // 3d array
        int[][][] a;
        System.out.println("Enter no. of sections, rows and columns:");
        int sec=sc.nextInt(), r=sc.nextInt(),c=sc.nextInt();
        a=new int[sec][r][c];
        for(int i=0;i<sec;i++){
            for(int j=0;j<r;j++){
                for(int k=0;k<c;k++){
                    a[i][j][k]=sc.nextInt();
                }
            }
        }
        System.out.println("3D ARRAY");
        for(int i=0;i<sec;i++){
            for(int j=0;j<r;j++){
                for(int k=0;k<c;k++){
                    System.out.print(a[i][j][k]+" ");
                    }System.out.println();
            }if(i<sec-1)
                System.out.println("Next block");} 
        System.out.print(Arrays.deepToString(a));
        System.out.println(); 

        // addition and subtraction of matrices
        System.out.println("Enter no. of rows and columns:");
        int row=sc.nextInt(),col=sc.nextInt();
        int[][] m1= new int[row][col], m2 = new int[row][col];
        System.out.print("Enter matrix 1 elements:");
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                m1[i][j]=sc.nextInt();
            }
        }
        System.out.print("Enter matrix 2 elements:");
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                m2[i][j]=sc.nextInt();
            }
        }
        
        int[][] m3 =new int[row][col];
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                m3[i][j] =m1[i][j] + m2[i][j];
            }
        }
        System.out.println("Addition of 2 matrices");
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                System.out.print(m3[i][j]+" ");
            }System.out.println();
        }

        
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                m3[i][j] =m1[i][j] - m2[i][j];
            }
        }
        System.out.println("Subtraction of 2 matrices");
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                System.out.print(m3[i][j]+" ");
            }System.out.println();
        } 
        
        // Matrix multiplication
        System.out.println("Enter no. of rows and columns OF FIRST MATRIX:");
        int row=sc.nextInt(),col=sc.nextInt();
        System.out.println("Enter no. of rows and columns OF SECOND MATRIX:");
        int rows=sc.nextInt(),cols=sc.nextInt();
        if(col!=rows) {
            System.out.print("Matrix multiplication not possible");
            }
        else{
            int[][] m1= new int[row][col], m2 = new int[rows][cols],result= new int[row][cols];
            System.out.print("Enter matrix 1 elements:");
            for(int i=0;i<row;i++){
                for(int j=0;j<col;j++){
                    m1[i][j]=sc.nextInt();
                }
            }
            
            System.out.print("Enter matrix 2 elements:");
            for(int i=0;i<rows;i++){
                for(int j=0;j<cols;j++){
                    m2[i][j]=sc.nextInt();
                }
            }

            for(int i=0;i<row;i++){
                for(int j=0;j<cols;j++){
                    result[i][j]=0;
                    for(int k=0;k<cols;k++){
                        result[i][j]+= m1[i][k] * m2[k][j];
                    }
                }
            }

            for(int i=0;i<row;i++){
                for(int j=0;j<cols;j++){
                System.out.print(result[i][j]+" ");
                }System.out.println();
            }
        } 


        // Transpose of a matrix
        int mat1[][] = {{1,2},{3,4}};
        int transpose[][]=new int[mat1[0].length][mat1.length];
        for(int i=0;i<mat1.length;i++){
            for(int j=0;j<mat1[0].length;j++){
                transpose[i][j]=mat1[j][i];
            }
        }
        for(int i=0;i<mat1.length;i++){
            for(int j=0;j<mat1[0].length;j++){
                System.out.print(transpose[i][j]+" ");
            }System.out.println();
        }
    }
}
