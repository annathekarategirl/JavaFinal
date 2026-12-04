class Item{
    private String name;
    private int health;
    private int money;
    public Item(String name, int health,int money){
        this.name = name;
        this.health = health;
        this.money = money;
    }
    public String getName(){
        return name;
    }
    public int getHealth(){
        return health;
    }
    public int getMoney(){
        return money;
    }
}