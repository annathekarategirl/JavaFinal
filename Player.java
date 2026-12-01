/**
 * 
 * Player
 */
//Anna
//AI generated bare bones getters, setters, and constructors using chatGPT

public class Player extends Person {

    private int happinessPoints;
    private int peopleFought;
    private int peopleOomfed;
    private double fightOomfRatio;
    private String name;

    public Player() {
    }

    public Player(int happinessPoints, int peopleFought,
              int peopleOomfed, double fightOomfRatio,
              String name) {
    this.happinessPoints = happinessPoints;
    this.peopleFought = peopleFought;
    this.peopleOomfed = peopleOomfed;
    this.fightOomfRatio = fightOomfRatio;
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
                System.out.print(oomf.getName()+" got you good!\n-10 health");
                minusHealth(10);
                
            }
            System.out.print("You have "+this.getHealth());
        }
        if(yourLost>oomfLost){
            System.out.print("You had a lil rough and tumble");
        }
        else{
            System.out.print("You won. But at what cost..?");
        }
        this.peopleFought++;
        
    }
}