/*Our group has only used resources indicated below that are allowable. Any use of AI followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. 
Anna M
Genesis I
Jamey B
Jiya M
12/7/2026*/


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
