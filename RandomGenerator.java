//Genesis Code Pray it works 
/*Our group has only used resources indicated below that are allowable. Any use of AI followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. 
Anna M
Genesis I
Jamey B
Jiya M
12/7/2026*/

import java.util.ArrayList;
//import java.util.list;
public class RandomGenerator{
    private ArrayList<String> wordList = new ArrayList();
    //private String wordleOftheDay = " "; 
    private String wordleOftheDay;
    //private Random rand; // Jusat declaring it 
    private ArrayList<Character> CorrectPostion;
    private ArrayList<Character>  WrongPostion;
    private  ArrayList<Character> IncorrectPostion; 
    private boolean ismatch;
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
        //System.out.print(this.wordleOftheDay);
        System.out.print(getwordleOftheDay());
    }
    public void setwordleOftheDay (String wordleOftheDay){
        this.wordleOftheDay=wordleOftheDay;
        System.out.print(this.wordleOftheDay);

        //wordleOftheDay = this.wordleOftheDay;
        // use this to set the word of the day 
    }
    public String getwordleOftheDay(){
        return wordleOftheDay; 
    }
    public void WordleEvalulator(){
        this.CorrectPostion = new ArrayList<>();
        this.WrongPostion = new ArrayList<>();
        this.IncorrectPostion = new ArrayList<>(); 
        


        //this.ismatch = false; 
    }








    //public String getchooseWord (String word){

    //}








}