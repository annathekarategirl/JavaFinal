import java.util.Scanner;
import java.util.InputMismatchException;
import javax.xml.validation.Schema;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
public class Menu{
    public static void main(String[] args) {
    //central menu system
        //ov
        //loop
        Boolean playing=true;
                System.out.print("");
        int score=0;
        Scanner scanner=new Scanner(System.in);
        int chooseGame=0;
        String name="";
        System.out.println("Enter name");
        name=scanner.next();
        while(playing){
        System.out.println("1: oomf brawl\n2: Genesis game\n3:JAmey game\n4:Jiya game");
        while(chooseGame!=1&&chooseGame!=2){
        try{
        chooseGame=scanner.nextInt();
        }catch(InputMismatchException ex){
            chooseGame=0;
            scanner.next();
        }}
        switch(chooseGame){
            
            case 1: score+=oomfBrawl(name); break;
            case 2: score+=gensisgame();break;
            case 3: score+=Jamygame(name);break;
            case 4: score+=Jiyagame();break;
            default: System.out.print("Not a game lol");
        }
        chooseGame=0;
        System.out.println("Score: "+score);
        System.out.println("Continue playing? 1 Yes 2 No");
        while(chooseGame!=1&&chooseGame!=2){
        try{
        chooseGame=scanner.nextInt();
        }catch(InputMismatchException ex){
            System.out.println("Input a number");
            chooseGame=0;
            scanner.next();
        }
    }
        switch(chooseGame){
            case 1: playing=true;break;
            case 2: playing=false;break;
            default: System.out.println("don't try to be funny");playing=false;break;
        }
        }
    }


       
//Anna tester; feel free to make your own testing file!

    public static int oomfBrawl(String name){
        //Init oomfs
        ArrayList<Oomf> oomfs=new ArrayList<>();
        Oomf joomf=new Oomf("J",new String[]{"Hey bud I'm J.","You like pizza?","Same.","Sup with you?"});
        Oomf alanOomf=new Oomf("Alan",new String[]{"Hello.","Are you here to check out a book?","No? That's okay. Let me know what I can assist you with.",
        "You say you are here to... \"oomf me up\"?","Okay then, that works."});
        Oomf winOomf=new Oomf("Winford",new String[]{"A","aa","f","f"});
        oomfs.add(joomf);
        oomfs.add(alanOomf);
        oomfs.add(winOomf);
        //The google told me Collections.shuffle();
        Collections.shuffle(oomfs);
     
        //Get name
        Scanner scanner= new Scanner(System.in);
        //System.out.println("Enter name");
        //String name=scanner.nextLine();
        Player player=new Player(100,name);
        System.out.println("Hi "+player.getName());
        //System.out.println(player.compareTo(oomfs.get(0)));
       // System.out.println(player.getName()+" oomf "+oomf.getName());
        for(int i=0;i<oomfs.size();i++){
            if(player.compareTo(oomfs.get(i))==1){
                System.out.println("You have the same name as "+oomfs.get(i).getName());
            }
        }

        //Pick oomf
        //Main game loop
        Oomf currentOomf;
        while(!oomfs.isEmpty()){

            currentOomf=oomfs.get(0);
            oomfs.remove(0);
            System.out.println("You approach "+currentOomf.getName());
            System.out.println("Do you want to fight them or say hi? (1 for fight, 2 for greet) ");
            //do some error handling
            
            int choiceFO=0;
            choiceFO=player.choiceFO();
            if(choiceFO==1){
                player.setHappiness(player.getHappiness()-25);
                player.fight(currentOomf);
                continue;
            }else if(choiceFO==2){
                currentOomf.printDialogue();
                player.addOomfed();
                player.setHappiness(player.getHappiness()+25);
            }
            System.out.print("Now that you got to know them, are you going to fight them? (1: yes, 2: no)");
            choiceFO=player.choiceFO();
            switch(choiceFO){
                case 1: player.setHappiness(player.getHappiness()-50);player.fight(currentOomf);continue;
                case 2: player.setHappiness(player.getHappiness()+25);System.out.println("Yay you have a friend!");player.addOomfed();continue;//Do happiness points somewhere
                default: System.out.println("Your ");continue;//error handling eventually
            }
        }
        player.ending();
        return player.getHappiness();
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