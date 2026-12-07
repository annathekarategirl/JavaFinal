/*
Author: Jiya :)
Purpose: error handling 
Created using ChatGPT because I didn't understand why I was getting an error in my hangman class
and didn't understand what it was until I found out I need this so it could display the exception. */

/*Our group has only used resources indicated below that are allowable. Any use of AI followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. 
Anna M
Genesis I
Jamey B
Jiya M
12/7/2026*/

public class InvalidGuessException extends Exception {
public InvalidGuessException(String message) {
super(message);
}
}
