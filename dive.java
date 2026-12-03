import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
class Player{
    private int oxygen;
    private int money;
    public  Player(){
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
public class dive{
    
    Scanner input = new Scanner(System.in);
    Random x = new Random();
    ArrayList<Item> items;
    public void main(String[] args){
        items = new ArrayList<>();
        items.add(new Item("gold coin",0,25));
        items.add(new Item("gold chest",-2,100));
        items.add(new Item("small tank",1,0));
        items.add(new Item("tank",3,0));
        items.add(new Item("large tank",5,0));
        items.add(new Item("lantern",1,0));
        items.add(new Item("sharp debre",-10,-50));
        items.add(new Item("trash",-1,-10));
        items.add(new Item("small treaure",0,35));
        items.add(new Item("debre",-5,-10));
        items.add(new Item("gold coin",0,25));
        System.out.println("welcome to your journy under the sea start by diveing and find treauser ");
        System.out.println("good luck");
        while(true){
            Player player = new Player();
            int currentOxygen = 0;
            boolean playing = true;
        while(playing){
            System.out.println("Current Depth: "+ currentOxygen+"/"+(player.getOxygen()));
            System.out.println("1. dive deeper");
            System.out.println("2. surface");
            int user = input.nextInt();
            if (user == 1){
                System.out.println("the water darkens");
                currentOxygen += x.nextInt(13)+1;
                if (currentOxygen > (player.getOxygen())){
                    System.out.println("you went too deep");
                    player.reset();
                    playing = false;
                }
                else if(currentOxygen == (player.getOxygen())){
                    System.out.println("you made it to a shipwreak just before running out of oxygen");
                    System.out.println("you found 3 items");
                    for(int i = 0; i < 3; i++){
                        Item z = items.get(x.nextInt(items.size()));
                        player.find(z);
                        System.out.println("thats amazing you found a"+(z.getName()));
                    }
                }
                else{
                    Item z = items.get(x.nextInt(items.size()));
                    player.find(z);
                    System.out.println("thats amazing you found a "+(z.getName()));
                }

            }
            if(user == 2){
                System.out.println("you returned to the surface");
                playing = false;
            }
        }
        System.out.println("current stats");
        System.out.println("money: "+player.getMoney());
        System.out.println("would you like to dive ageain");
        System.out.println("1. yes");
        System.out.println("2. no");
        int user = input.nextInt();
        if(user == 2){
            break;
        }
    }
}}
