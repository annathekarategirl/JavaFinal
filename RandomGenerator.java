//Genesis Code Pray it works 
import java.util.ArrayList;
//import java.util.list;
public class RandomGenerator{
    private ArrayList<String> wordList = new ArrayList();
    private String wordleOftheDay = " "; 
    //private Random rand; // Jusat declaring it 
    public RandomGenerator(){
        //Random rand = new Random(); // I am intializes random to use later 
        this.wordList.add("bean");
        this.wordList.add("rice");
        this.wordList.add("time");
        this.wordList.add("write");


    }
    public void ChooseWord(){ //RYANS + ANNAS BRAIN CELLS
        int val= (int)Math.random()*wordList.size();
        this.wordleOftheDay=wordList.get(val);
        System.out.print(this.wordleOftheDay);
        //System.out.print("b");
    }
    //public String setwordleOftheDay (String wordleOftheDay){
        //wordleOftheDay = this.wordleOftheDay;
    //}
    //public String getchooseWord (String word){

    //}








}