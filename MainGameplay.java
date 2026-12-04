import java.util.Scanner;
public class MainGameplay {
    public static void  main(String[] args){
        // Make my main wordle class object 
        WordleGame wordle =new WordleGame();
        Scanner myScanner = new Scanner(System.in);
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
            if (wordle.getIsMatch()) {
            System.out.println("You guessed it!");
        }
        }
        if (counter == 0){
            System.out.println("Out of tries! The word was: " + wordle.getwordleOftheDay());

        }

        }
    }

    
//}
