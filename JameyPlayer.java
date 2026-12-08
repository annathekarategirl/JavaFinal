/*Our group has only used resources indicated below that are allowable. Any use of AI followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. 
Anna M
Genesis I
Jamey B
Jiya M
12/7/2026*/

/**
*Jamey Player
    */

class JameyPlayer extends Person{
    private int money;
    private int health=25;
    public  JameyPlayer(){
        health = 25;
        money = 0;
    }
    /**
    *Finds item
    @param thing the item
    */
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
    /**
    *Resets values
    */
    public void reset(){
        health = 25;
        money = 0;
    }
}
