/*
Author: Jiya :)
Purpose: this is the file that will help manage the secret word & everything related to it. 
*/
// I have only used resources indicated that are allowable.
//The work submitted is my, and only my work.
import java.util.ArrayList;
public class Word {

    //stores the secret word
    private String secretWord;

    //creates a word object
    public Word(String secretWord) {
        this.secretWord = secretWord.toLowerCase();
    }

    //returns the secret word
    public String getSecretWord() {
        return secretWord;
    }

    //changes the secret word
    public void setSecretWord(String secretWord) {
        this.secretWord = secretWord.toLowerCase();
    }

    //checks if the guessed letter is in the word
    public boolean checkLetter(char letter) {
        return secretWord.indexOf(letter) >= 0;
    }

    //displays guessed letters and blanks for letters not guessed
    public String displayWord(ArrayList<Character> guessedLetters) {
        String display = "";

        for (int i = 0; i < secretWord.length(); i++) {
            char letter = secretWord.charAt(i);

            if (guessedLetters.contains(letter)) {
                display += letter + " ";
            } else {
                display += "_ ";
            }
        }

        return display;
    }

    //checks if every letter in the word has been guessed
    public boolean isComplete(ArrayList<Character> guessedLetters) {
        for (int i = 0; i < secretWord.length(); i++) {
            if (!guessedLetters.contains(secretWord.charAt(i))) {
                return false;
            }
        }

        return true;
    }

    //returns a string describing the word
    @Override
    public String toString() {
        return "Secret word: " + secretWord;
    }
}
