//Genesis Code Pray it works 
import java.util.ArrayList;
import  java.util.Random;
//import java.util.list;
public class RandomGenerator{
    private ArrayList<String> wordList = new ArrayList();
    private String wordleOftheDay = " "; 
    private Random rand; // Jusat declaring it 
    public RandomGenerator(){
        Random rand = new Random(); // I am intializes random to use later 
        this.wordList.add("bean");
        this.wordList.add("rice");
        this.wordList.add("time");
        this.wordList.add("write");
        //chooseWord()

    }
    public void ChooseWord(){
        int val = this.rand.nextInt(wordList.size());
        this.wordleOftheDay=wordList.get(val);
        System.out.print(this.wordleOftheDay);


    }








}