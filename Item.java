class Item{
    private String name;
    private int oxygen;
    private int money;
    public Item(String name, int oxygen,int money){
        this.name = name;
        this.oxygen = oxygen;
        this.money = money;
    }
    public String getName(){
        return name;
    }
    public int getOxygen(){
        return oxygen;
    }
    public int getMoney(){
        return money;
    }
}