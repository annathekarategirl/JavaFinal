import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;
public class Menu{
    public static void main(String[] args) {
    //central menu system
        //ov
        //loop
        int score=0;
        Scanner scanner=new Scanner(System.in);
        int chooseGame=0;
        System.out.print("1: oomf brawl\n2: Genesis game\n3:JAmey game\n4:Jiya game");
        chooseGame=scanner.nextInt();
        switch(chooseGame){
            case 1: score+=oomfBrawl(); break;
        }
    }

    public static int oomfBrawl(){
        return 1;
    }
    public static int gensisgame(){
        return 1;
    }
    public static int Jamygame(String name){
        
JameyPlayer JameyPlayer = new JameyPlayer();
        Scanner input = new Scanner(System.in);
    Random x = new Random();
    ArrayList<Item> items;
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
        Item goodCreature = new Item("good Creature", -1,-10);
        Item badCreature = new Item("Creature", -5,-30);
        Item sub = new Item("explosion", -20,-20);        
        Item pirateToken = new Item("token", 10,500);
        System.out.println("welcome to your journy under the sea start by diveing and find treauser ");
        System.out.println("good luck");
        //runs forever until quit
        while(true){
            int currentHealth = 0;
            boolean playing = true;
        //per round loop
        while(playing){
            try{
            //asks the user what they want to do
            System.out.println("Current Depth: "+ currentHealth+"/"+(JameyPlayer.getHealth()));
            System.out.println("1. dive deeper");
            System.out.println("2. surface");
            int user = input.nextInt();
            int eventChance = x.nextInt(100)+1;
            //gives the user random events
            if(eventChance <= 10){
                System.out.println("A creature attacked you ");
                System.out.println("luckaly you were able to escape with little damage");
                JameyPlayer.find(goodCreature);
            }
            else if(eventChance <= 20){
                System.out.println("A creature attacked you ");
                System.out.println("luckaly you were able to escape");
                JameyPlayer.find(badCreature);
            }
            if(eventChance == 21){
                System.out.println("a submarine nearbye imploded");
                System.out.println("the blast throws you down deeper");
                JameyPlayer.find(sub);
            }
            else if(eventChance == 69){
                System.out.println("you obtained the fortnite pirate token ");
                System.out.println("youve been given all this world has to offer");
                JameyPlayer.find(pirateToken);
            }
            //add depthg to the users depth and calculates what that means for the player 
            if (user == 1){
                System.out.println("the water darkens");
                currentHealth += x.nextInt(13)+1;
                if (currentHealth > (JameyPlayer.getHealth())){
                    System.out.println("you went too deep");
                    JameyPlayer.reset();
                    playing = false;
                }
                else if(currentHealth == (JameyPlayer.getHealth())){
                    System.out.println("you made it to a shipwreak just before running out of health");
                    System.out.println("you found 3 items");
                    for(int i = 0; i < 3; i++){
                        Item z = items.get(x.nextInt(items.size()));
                        JameyPlayer.find(z);
                        System.out.println("thats amazing you found a "+(z.getName()));
                    }
                }
                else{
                    Item z = items.get(x.nextInt(items.size()));
                    JameyPlayer.find(z);
                    System.out.println("thats amazing you found a "+(z.getName()));
                }

            }
            if(user == 2){
                System.out.println("you returned to the surface");
                playing = false;
            }
        }
        catch(InputMismatchException e){
            System.out.println("plese enter a numebr next time");
            input.next();
        }
    }
        //end of round stats and asks user if they want to play agean
        System.out.println("current stats");
        System.out.println("money: "+JameyPlayer.getMoney());
        System.out.println("would you like to dive ageain");
        System.out.println("1. yes");
        System.out.println("2. no");
        int user = input.nextInt();
        if(user == 2){
            break;
        }
    }
    return 4;
}
  
    
    public static int Jiyagame(){
        return 1;
    }
}