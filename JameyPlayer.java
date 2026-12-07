// I have only used resources indicated that are allowable.
//The work submitted is my, and only my work.
class JameyPlayer extends Person{
    private int money;
    private int health=21;
    public  JameyPlayer(){
        health = 21;
        money = 0;
    }
    public void find(Item thing){
        health += thing.getHealth();
        money += thing.getMoney();
    }
    public int getMoney(){
        return money;
    }
    public int getHealth(){
        return health;
    }
    public void reset(){
        health = 21;
        money = 0;
    }
}