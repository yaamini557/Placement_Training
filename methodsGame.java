import java.util.Scanner;
class methodsGame{
    Scanner sc=new Scanner(System.in);
    static void startgame(){
        Scanner sc=new Scanner(System.in);
        String secretword="JAVA";
        int attempt=3;
        boolean won=false;
        for(int i=1;i<=attempt;i++){
            dispHint(i);
            System.out.println("Enter your guess:");
            String guess =sc.nextLine();
            if(guess.equalsIgnoreCase(secretword)){
                 System.out.println("You won");
                 won=true;
                 break;
            }else{
                System.out.println("wrong guess");
                System.out.println("Remaining Attempt "+(attempt-i));
            }
        }if(!won){
            System.out.println("Game over");
        }
    }
    static void dispHint(int a){
            if(a==1){
                System.out.println("Hint 1: it is a language");
            }else if(a==2){
                System.out.println("Hint 2: it is a programming language");
            }else if(a==3){
                System.out.println("Hint 3: It has 4 letters");
            }
    }
    public static void main(String[] args){
        
        System.out.println("WELCOME TO GUESSING WORD CHALLENGE \nGUESS THE WORD IN 3 ATTEMPTS ");
        startgame();
    }
}
        
    
