/*
Author: Jiya :)
Purpose: keeps track of the player's progress throughout the game. 
*/
import java.util.ArrayList;

public class User {

    private String name;
    //stores all letters the player has guessed
    private ArrayList<Character> guessedLetters;
    private int attemptsLeft;

    //creates a new player with six attempts
    public User(String name) {
        this.name = name;
        guessedLetters = new ArrayList<>();
        attemptsLeft = 6;
    }

    //returns the player's name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    //returns the list of guessed letters
    public ArrayList<Character> getGuessedLetters() {
        return guessedLetters;
    }

    //updates the list of guessed letters
    public void setGuessedLetters(ArrayList<Character> guessedLetters) {
        this.guessedLetters = guessedLetters;
    }

    public int getAttemptsLeft() {
        return attemptsLeft;
    }

    //changes the number of attempts remaining
    public void setAttemptsLeft(int attemptsLeft) {
        this.attemptsLeft = attemptsLeft;
    }

    //adds a guess if the player has not guessed that letter before
    public boolean makeGuess(char letter) {
        letter = Character.toLowerCase(letter);

        if (guessedLetters.contains(letter)) {
            return false;
        }

        guessedLetters.add(letter);
        return true;
    }

    // removes one attempt after an incorrect guess
    public void loseAttempt() {
        attemptsLeft--;
    }

    // returns the player's information
    @Override
    public String toString() {
        return "Player: " + name +
               "\nAttempts left: " + attemptsLeft +
               "\nGuessed letters: " + guessedLetters;
    }
}

