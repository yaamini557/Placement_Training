class pah_dec10{
    public static void main(String[] args) {
//12345 in inverted right triangle 
        for(int i=5;i>0;i--){
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }System.out.println();
        }

// * pattern - right angled triangle
        for(int a=1;a<6;a++){
            for(int b=1;b<=a;b++){
                System.out.print("*");
                }System.out.println();
        }
    }
}