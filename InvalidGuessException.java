/*
Author: Jiya :)
Purpose: error handling 
Created using ChatGPT because I didn't understand why I was getting an error in my hangman class
and didn't understand what it was until I found out I need this so it could display the exception. */

// I have only used resources indicated that are allowable.
//The work submitted is my, and only my work.

public class InvalidGuessException extends Exception {
public InvalidGuessException(String message) {
super(message);
}
}
