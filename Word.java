/*
Author: Jiya :)
Purpose: this is the file that will help manage the secret word. 
*/

import java.util.ArrayList;

public class Word {
    private String secretWord;

    //constructor
    public Word(String secretWord) {
        this.secretWord = secretWord.toLowerCase();
    }

    //getter
    public String getSecretWord() {
        return secretWord;
    }

    //setter
    public void setSecretWord(String secretWord) {
        this.secretWord = secretWord.toLowerCase();
    }

    //checks if the letter is there or not 
    public boolean checkLetter(char letter) {
        return secretWord.indexOf(Character.toLowerCase(letter)) >= 0;
    }
