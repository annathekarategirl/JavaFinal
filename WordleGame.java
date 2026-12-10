/*Our group has only used resources indicated below that are allowable. Any use of AI followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. 
Anna M
Genesis I
Jamey B
Jiya M
12/7/2026*/

import java.util.ArrayList;

public class WordleGame {
    private ArrayList<String> wordList = new ArrayList<>();
    private String wordleOftheDay;
    private ArrayList<Character> CorrectPostion;
    private ArrayList<Character> IncorrectWord;
    private ArrayList<Character> WrongPostion;
    private boolean ismatch;


    WordleGame(){
        this.wordList.add("bean");
        this.wordList.add("rice");
        this.wordList.add("time");
        this.wordList.add("food");
        this.wordList.add("fine");
        this.wordList.add("nine");
        this.wordList.add("line");
        this.wordList.add("mine");
        this.wordList.add("dime");

        this.CorrectPostion = new ArrayList<>();
        this.WrongPostion = new ArrayList<>();
        this.IncorrectWord = new ArrayList<>();
        this.ismatch = false;
    }
    public void ChooseWord(){
        //int val = (int)Math.random()*wordList.size();
        int val = (int)(Math.random()*wordList.size());
        this.wordleOftheDay=wordList.get(val);
        //System.out.print(getwordleOftheDay());
    }
    public  void  setwordleOftheDay(String wordleOftheDay){
        this.wordleOftheDay=wordleOftheDay;
    }
    public String getwordleOftheDay(){
        return  wordleOftheDay;
    }
    public void setCorrectPostion(ArrayList<Character> CorrectPostion ){
        this.CorrectPostion = CorrectPostion;
    }
    public ArrayList<Character> getCorrectPostion(){
        return  CorrectPostion;
    }
    public void setIncorrectWord(ArrayList<Character> IncorrectWord ){
        this.IncorrectWord = IncorrectWord;
    }
    public ArrayList<Character> getIncorrectWord(){
        return  IncorrectWord;
    }
    public void setWrongPostion(ArrayList<Character> WrongPostion ){
        this.WrongPostion = WrongPostion;
    }
    public ArrayList<Character> getWrongPostion(){
        return  WrongPostion;
    }
    public void setIsMatch(boolean  ismatch){
        this.ismatch = ismatch;
    }
    public boolean getIsMatch(){
        return  ismatch;
    }


    public void wordleEvalulator(String userGuess){
        for (int i=0; i < 4; i++ ){
            if(userGuess.equalsIgnoreCase(this.wordleOftheDay)){
                this.ismatch = true; 
            }
            if (userGuess.charAt(i) == this.wordleOftheDay.charAt(i)){
                this.CorrectPostion.add(userGuess.charAt(i));
            } else if(this.wordleOftheDay.contains(userGuess.charAt(i)+"")){
                this.WrongPostion.add(userGuess.charAt(i));
                
            }else{
                this.IncorrectWord.add(userGuess.charAt(i));
            }

            //}else if(this.wordleOftheDay.indexOf(userGuess.charAt(i))!=-1){
                //this.WrongPostion.add(userGuess.charAt(i));

           // } else{
                //this.IncorrectWord.add(userGuess.charAt(i));
            //}
        }
    }
    public void Feedback(){
        System.out.println("Your Incorrect words are: " + getIncorrectWord());
        System.out.println("Your Correct words are: " + getCorrectPostion());
        System.out.println("Your correct words in the wrong postion are: " + getWrongPostion());
        getCorrectPostion().clear();
        getIncorrectWord().clear();
        getWrongPostion().clear();


    }


    

}
