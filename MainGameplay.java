// I have only used resources indicated that are allowable.
//The work submitted is my, and only my work.
import java.util.Scanner;
public class MainGameplay {
    public static void  main(String[] args){
        // Make my main wordle class object 
        int score=Wordle();
        }
        public static int Wordle(){
        WordleGame wordle =new WordleGame();
        Scanner myScanner = new Scanner(System.in);
        //Making a player object
        //WordlePlayer myplayer = new WordlePlayer(name);
        WordlePlayer myplayer = new WordlePlayer();

        //System.out.println("Enter your word guess !");
        //String userGuess = myScanner.nextLine();
        int counter = 5; 
        wordle.ChooseWord();
        while((wordle.getIsMatch()!=true) && (counter > 0) ){
            System.out.println("Enter your word guess !");
            String userGuess = myScanner.nextLine();
            //userGuess.nextLine();
            wordle.wordleEvalulator(userGuess);
            wordle.Feedback();
            counter -= 1; 
            myplayer.minusHealth();
            if (wordle.getIsMatch()) {
            System.out.println("You guessed it!");
            //myplayer.minusHealth()+100;
            myplayer.setHealth(myplayer.getHealth()+100);


        }
        }
        if (counter == 0){
            System.out.println("Out of tries! The word was: " + wordle.getwordleOftheDay());

        }
        System.out.println(myplayer.getHealth());
        //System.out.print(counter);
        return (myplayer.getHealth());
        
        }
    }

    
//}
