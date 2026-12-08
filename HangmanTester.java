/*
Author: Jiya :)
Purpose: testing yayyyyyyy
Date: 12/7/2026
*/
/*Our group has only used resources indicated below that are allowable. Any use of AI followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. 
Anna M
Genesis I
Jamey B
Jiya M
12/7/2026*/

import java.util.ArrayList;
import java.util.Scanner;

public class HangmanTester {

public static void main(String[] args) {

Jiyagame();

}
public static void Jiyagame(){
    Scanner input = new Scanner(System.in);

System.out.print("Enter your name: ");
String playerName = input.nextLine();

Hangman game = new Hangman(playerName);
game.startGame();

// tests the word class
Word testWord = new Word("apple");

ArrayList<Character> guesses = new ArrayList<>();
guesses.add('a');
guesses.add('p');

System.out.println("testing word class:");

// tests displaying the guessed letters
System.out.println("expected: a p p _ _");
System.out.println("actual: " + testWord.displayWord(guesses));

// tests checking if a letter is in the word
System.out.println("expected: true");
System.out.println("actual: " + testWord.checkLetter('a'));

// tests checking if the word is complete
System.out.println("expected: false");
System.out.println("actual: " + testWord.isComplete(guesses));

// tests the user class
User testUser = new User("yo");

System.out.println("\ntesting user class:");

// tests getting the player's name
System.out.println("expected: yo");
System.out.println("actual: " + testUser.getName());

// tests adding a new guess
System.out.println("expected: yo");
System.out.println("actual: " + testUser.makeGuess('a'));

// tests preventing duplicate guesses
System.out.println("expected: false");
System.out.println("actual: " + testUser.makeGuess('a'));

// tests losing an attempt
testUser.loseAttempt();

System.out.println("expected: 5");
System.out.println("actual: " + testUser.getHealth());

// starts an actual hangman game
System.out.println("\nstarting hangman game!");
}
}

