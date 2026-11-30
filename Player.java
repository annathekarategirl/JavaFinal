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
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
    }

    public int getHappiness() {
        return happinessPoints;
    }

    public void setHappiness(int points) {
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
    }

    public void addOomfed() {
    }

    public void fight() {
    }
}