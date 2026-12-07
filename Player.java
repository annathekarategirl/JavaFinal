/**
 * 
 * Player
 */
//Anna
//AI generated bare bones getters, setters, and constructors using chatGPT
/*Our group has only used resources indicated below that are allowable. Any use of AI followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. 
Anna M
Genesis I
Jamey B
Jiya M
12/7/2026*/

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

    public Player(int happinessPoints,String name, int health) {
    this.happinessPoints = happinessPoints;
    this.peopleFought = 0;
    this.peopleOomfed = 0;
    this.fightOomfRatio = 0;
    super(name,health);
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
        if(this.peopleOomfed!=0){
        fightOomfRatio=this.peopleFought/this.peopleOomfed;
        }else{
            return 1;
        }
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
        System.out.println("You started with 100 happiness points. You now have "+this.getHappiness()+".\nYou fought "+this.getFought()+" people and oomfed "+this.getOomfed()+" people.");
        if(this.getRatio()>=.66){
            System.out.print("You chose violence. I hope you're happy. Oh wait, you're not.");
        }else if(this.getRatio()<.66 && this.getRatio()>.33){
            System.out.print("You were neutral. You chose your friends and enemies with much consideration");
        }else if(fightOomfRatio<=.33){
            System.out.print("Yayy happy happy joy joy you love friends yayyy");
        }

    }
    public int choiceFO(){
        int choiceFO=0;
            while(choiceFO!=1&&choiceFO!=2){
                choiceFO=scanner.nextInt();
                if(choiceFO!=1&&choiceFO!=2){
                System.out.println("1 or 2");
                }
            }
            return choiceFO;
    }
}