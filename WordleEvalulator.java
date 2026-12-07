/*Our group has only used resources indicated below that are allowable. Any use of AI followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. 
Anna M
Genesis I
Jamey B
Jiya M
12/7/2026*/

import java.util.ArrayList;

public class WordleEvalulator implements Comparable<WordleEvalulator> {
    private ArrayList<Character> CorrectPostion;
    private ArrayList<Character>  WrongPostion;
    private  ArrayList<Character> IncorrectPostion; 
    private boolean ismatch;
    //compare the letters and that would be day word. 

    public WordleEvalulator(){
        this.CorrectPostion = new ArrayList<>();
        this.WrongPostion = new ArrayList<>();
        this.IncorrectPostion = new ArrayList<>(); 
        this.ismatch = false; 
    }
    ///implemet comparbe ot to check the enntirety of the word, and use a  loop to check the indvidual words ~ and set ismatch equal to ture 
    /// then do an else blockj from the compare to to check the words in correct portions and incorrect portion etc 
    /// @]]
    @Override
     public int compareTo(WordleEvalulator word){
        //if(word.equals(wordoftheday)){
        //return 1 else return 0}
        return 0;
    }
}
