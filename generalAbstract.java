// I have only used resources indicated that are allowable.
//The work submitted is my, and only my work.
public abstract class generalAbstract {
    private String name;
    private int health;
    generalAbstract(){

    }
    //constructor
    public generalAbstract(String name, int health) {
        this.name = name;
        this.health = health;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }
}
