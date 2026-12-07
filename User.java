/*
Author: Jiya :)
Purpose: keeps track of the player's progress throughout the game. 
*/
// I have only used resources indicated that are allowable.
//The work submitted is my, and only my work.
import java.util.ArrayList;
public class User extends Person {

    // stores all letters the player has guessed
    private ArrayList<Character> guessedLetters;

    // creates a new player with six attempts
    public User(String name) {
        super(name, 6);
        guessedLetters = new ArrayList<>();
    }

    // returns list of guessed letters
    public ArrayList<Character> getGuessedLetters() {
        return guessedLetters;
    }

    // updates info
    public void setGuessedLetters(ArrayList<Character> guessedLetters) {
        this.guessedLetters = guessedLetters;
    }

    // adds a guess if the player has not guessed that letter before
    public boolean makeGuess(char letter) {
        letter = Character.toLowerCase(letter);

        if (guessedLetters.contains(letter)) {
            return false;
        }

        guessedLetters.add(letter);
        return true;
    }

    // removes one attempt if incorrect
    public void loseAttempt() {
        setHealth(getHealth() - 1);
    }

    // returns info
    @Override
    public String toString() {
        return "Player: " + getName() +
               "\nAttempts left: " + getHealth() +
               "\nGuessed letters: " + guessedLetters;
    }
}
