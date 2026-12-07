// I have only used resources indicated that are allowable.
//The work submitted is my, and only my work.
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
