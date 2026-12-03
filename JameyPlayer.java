class JameyPlayer{
    private int oxygen;
    private int money;
    public  JameyPlayer(){
        oxygen = 21;
        money = 0;
    }
    public void find(Item thing){
        oxygen += thing.getOxygen();
        money += thing.getMoney();
    }
    public int getMoney(){
        return money;
    }
    public int getOxygen(){
        return oxygen;
    }
    public void reset(){
        oxygen = 21;
        money = 0;
    }
}