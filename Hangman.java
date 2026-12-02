/*
Author: Jiya :)
Purpose: this is the file that will help compile hangman and connect the dots between the other 2 files (User & Word). 
*/

import java.util.Scanner;
import java.util.Random;

public class Hangman{
   private Word word;
   private Player player;

  //constructor
  public Hangman(String playerName){
    String[] words = {
      "computer",
      "school",
      "keyboard",
      "programming",
      "christmas",
      "summer",
      "birthday",
      "graduation",
      "olympiad"
}; 

  //helps java select random words 
  Random random = new Random(); 

  //picks random index from the array
  String selectedWord = words[random.nextInt(words.length)];

  //user's name & word
  word = new Word(selectedWord);
  user = new User(userName);
}
  // getters
    public Word getWord() {
        return word;
    }
    public User getUser() {
        return player;
    }
  // setters
    public void setWord(Word word) {
        this.word = word;
    }

    public void setUser(User user) {
        this.user = user;
    }
