import java.util.Random;
import java.util.Scanner;
class rockPaperScissor{
    public static void main(String[] args) {
        rockPaperScissor rps=new rockPaperScissor();
        rps.startGame();
    }
    void computerChoice(int playChoice){
        int p=playChoice;
        Random r=new Random();
        int compChoice=r.nextInt(3)+1;
        displayChoice(compChoice,p);
    }
    void displayChoice(int compChoice,int playChoice){
        int n=compChoice;
        System.out.println("Computer's choice: ");
        if(n==1){System.out.println("1. Rock");}
        else if(n==2){System.out.println("2. Paper");}
        else if(n==3){System.out.println("3. Scissor");
        }checkWin(playChoice,compChoice);
    }
    void startGame(){
        System.out.println("WELCOME TO ROCK PAPER SCISSOR GAME \n Enter your choice:");
        Scanner sc=new Scanner(System.in);
        System.out.println("1. Rock \n2. Paper \n3. Scissor");
        int playChoice=sc.nextInt();
        computerChoice(playChoice);
    }
    void checkWin(int p, int c){
        if(p==c ){
            System.out.println("Draw");
        }
        else if((p==2 && c==1) || (p==1 && c==3)){
            System.out.println("You win");
        }
        else if(p==3 && c==2){
            System.out.println("You win");
        }else{
            System.out.println("Computer wins");
        }
    }
}