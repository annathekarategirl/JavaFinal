/**
 * 
 * Player
 */
//Anna
//AI generated bare bones getters, setters, and constructors using chatGPT
import java.util.Scanner;
public class Player extends Person {

    private int happinessPoints;
    private int peopleFought;
    private int peopleOomfed;
    private double fightOomfRatio;
    private String name;
    Scanner scanner=new Scanner(System.in);
    public Player() {
    }

    public Player(int happinessPoints,String name) {
    this.happinessPoints = happinessPoints;
    this.peopleFought = 0;
    this.peopleOomfed = 0;
    this.fightOomfRatio = 0;
    super(name);
}

    public String getName() {
        return super.getName();
    }

    public void setName(String name) {
        super.setName(name);
    }

    public int getHappiness() {
        return happinessPoints;
    }

    public void setHappiness(int points) {
        this.happinessPoints = points;
    }

    public double getRatio() {
        fightOomfRatio=this.peopleFought/this.peopleOomfed;
        return fightOomfRatio;
    }

    public int getFought() {
        return peopleFought;
    }

    public int getOomfed() {
        return peopleOomfed;
    }

    public void addFought() {
        this.peopleFought++;
    }

    public void addOomfed() {
        this.peopleOomfed++;
    }

    public void fight(Oomf oomf) {
        int yourLost=0;
        int oomfLost=0;
        for(int i=0; i<5;i++){
            if(Math.random()>.5){
                System.out.println(oomf.getName()+" got you good!\n-10 health");
                this.minusHealth(10);
                yourLost+=10;
            }else{
                System.out.println("You beat "+oomf.getName()+" up!\nThey lost 10 health");
            }
            System.out.println("You have "+this.getHealth());
            String input=scanner.nextLine();
        }
        if(yourLost>oomfLost){
            System.out.println("You had a lil rough and tumble...and lost. Everyone point and laugh!");
        }
        else{
            System.out.println("You won. But at what cost..?");
        }
        this.peopleFought++;
        
    }
    public void ending(){
        System.out.println("You met a lot of people today.");
        System.out.print("You started with 100 happiness points. You now have "+this.get)
    }
}