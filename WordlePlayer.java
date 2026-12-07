// I have only used resources indicated that are allowable.
//The work submitted is my, and only my work.

public class WordlePlayer extends Person{
    private String name="y/n";
    protected int health=600;

    public WordlePlayer() {
        this.name=name;
        this.health=health;

    }
    public WordlePlayer(String name){
        this.name = name;
        this.health = 600; 
    }
    public void setName(String name){
        this.name = name;
    }
    public void setHealth (int health){
        this.health = health;
    }
    public String getName(){
        return name; 
    }
    public int getHealth(){
        return health;
    }
    public void minusHealth(){

        this.health-=100;

    }


    //make try catch exception 

    

}
