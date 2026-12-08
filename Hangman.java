/*
Author: Jiya :)
Purpose: this is the file that will help compile hangman and connect the dots between all the other files. 
Date: 12/7/2026
*/
/*Our group has only used resources indicated below that are allowable. Any use of AI followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. 
Anna M
Genesis I
Jamey B
Jiya M
12/7/2026*/

import java.util.Random;
import java.util.Scanner;

public class Hangman {

    //stores the word and player objects
    private Word word;
    private User user;

    //creates a new game and randomly selects a word
    public Hangman(String playerName) {
        String[] words = {
            "computer", "elephant", "basketball",
            "school", "chocolate", "mountain",
            "dinosaur", "rainbow", "computer", "school",
            "keyboard","programming","christmas","summer",
            "birthday","graduation","olympiad"
        };

        Random random = new Random();
        String selectedWord = words[random.nextInt(words.length)];

        word = new Word(selectedWord);
        user = new User(playerName);
    }

    // returns the word object
    public Word getWord() {
        return word;
    }

    // changes the word object
    public void setWord(Word word) {
        this.word = word;
    }

    // returns the user object
    public User getUser() {
        return user;
    }

    //changes the user object
    public void setUser(User user) {
        this.user = user;
    }

    //starts the hangman game
    public void startGame() {
        Scanner input = new Scanner(System.in);

        System.out.println("\nWelcome to Hangman, " + user.getName() + "!");

        //continues while the player has attempts and has not won
        while (user.getHealth() > 0 &&
               !word.isComplete(user.getGuessedLetters())) {

            System.out.println("\nWord: " +
                word.displayWord(user.getGuessedLetters()));

            System.out.println("Attempts left: " +
                user.getHealth());

            System.out.println("Guessed letters: " +
                user.getGuessedLetters());

            System.out.print("Guess a letter: ");
            String guess = input.nextLine().toLowerCase();

            try {
                //makes sure the player enters exactly one letter
                if (guess.length() != 1 ||
                    !Character.isLetter(guess.charAt(0))) {

                    throw new InvalidGuessException(
                        "Please enter exactly one letter."
                    );
                }

                char letter = guess.charAt(0);

                //checks if the letter was already guessed
                if (!user.makeGuess(letter)) {
                    System.out.println("You already guessed that letter!");
                    continue;
                }

                //checks whether the guessed letter is correct
                if (word.checkLetter(letter)) {
                    System.out.println("Correct guess!");
                } else {
                    System.out.println("Incorrect guess!");
                    user.loseAttempt();
                }

            } catch (InvalidGuessException e) {
                //displays the error message for an invalid guess
                System.out.println(e.getMessage());
            }
        }

        //displays the final game result
        displayResult();
    }

    //checks whether the player won or lost
    public void displayResult() {
        if (word.isComplete(user.getGuessedLetters())) {
            System.out.println("\nCongratulations, " +
                user.getName() + "! You won!");
        } else {
            System.out.println("\nGame over! Better luck next time.");
            System.out.println("The word was: " + word.getSecretWord());
        }
    }

    //returns a description of the game
    @Override
    public String toString() {
        return "Hangman game for " + user.getName();
    }
}
