/*Our group has only used resources indicated below that are allowable. Any use of AI followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. 
Anna M
Genesis I
Jamey B
Jiya M
12/7/2026*/
//Manager class with everyone's game methods.

import java.util.ArrayList;
import java.util.Collections;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class Game {
        
        /**Anna's game. Choose to fight or befriend people
        *@param name Player name
        *@return happinessPoints points based on player choices*/
        
        public static int oomfBrawl(String name){
        //Init oomfs
        ArrayList<Oomf> oomfs=new ArrayList<>();
        Oomf joomf=new Oomf("J",100,new String[]{"Hey bud I'm J.","You like pizza?","Same.","Sup with you?"});
        Oomf alanOomf=new Oomf("Alan",100,new String[]{"Hello.","Are you here to check out a book?","No? That's okay. Let me know what I can assist you with.",
        "You say you are here to... \"oomf me up\"?","Okay then, that works."});
        Oomf winOomf=new Oomf("Winford",100,new String[]{"A","aa","f","f"});
        oomfs.add(joomf);
        oomfs.add(alanOomf);
        oomfs.add(winOomf);
        //The google told me Collections.shuffle();
        Collections.shuffle(oomfs);
     
        //Get name
        Scanner scanner= new Scanner(System.in);
        System.out.println("Enter name");
        //String name=scanner.nextLine();
        Player player=new Player(100,name,100);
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
            try{

            currentOomf=oomfs.get(0);
            System.out.println("You approach "+currentOomf.getName());
            System.out.println("Do you want to fight them or say hi? (1 for fight, 2 for greet) ");
            //do some error handling
            int choiceFO = scanner.nextInt();
            choiceFO=player.choiceFO();
            if(choiceFO==1){
                player.setHappiness(player.getHappiness()-25);
                player.fight(currentOomf);
                oomfs.remove(0);
                continue;
            }else if(choiceFO==2){
                currentOomf.printDialogue();
                player.addOomfed();
                player.setHappiness(player.getHappiness()+25);
            }
                //Choose again
            System.out.print("Now that you got to know them, are you going to fight them? (1: yes, 2: no)");
               choiceFO = scanner.nextInt();
            switch(choiceFO){
                case 1: player.setHappiness(player.getHappiness()-50);player.fight(currentOomf);oomfs.remove(0);continue;
                case 2: player.setHappiness(player.getHappiness()+25);System.out.println("Yay you have a friend!");player.addOomfed();oomfs.remove(0);continue;//Do happiness points somewhere
                default: System.out.println("Your ");oomfs.remove(0);continue;//error handling eventually
            }
        }
        catch(InputMismatchException e){
            System.out.println("plese enter a numebr next time");
            scanner.next();
        }}
        player.ending();
                //Adds happiness to overall score
        return player.getHappiness();
    }
    

    
    public static int Wordle(){
        WordleGame wordle =new WordleGame();
        Scanner myScanner = new Scanner(System.in);
        //Making a player object
        //WordlePlayer myplayer = new WordlePlayer(name);
        WordlePlayer myplayer = new WordlePlayer();

        //System.out.println("Enter your word guess !");
        //String userGuess = myScanner.nextLine();
        int counter = 5; 
        wordle.ChooseWord();
        while((wordle.getIsMatch()!=true) && (counter > 0) ){
            System.out.println("Enter your word guess !");
            String userGuess = myScanner.nextLine();
            //userGuess.nextLine();
            wordle.wordleEvalulator(userGuess);
            wordle.Feedback();
            counter -= 1; 
            myplayer.minusHealth();
            if (wordle.getIsMatch()) {
            System.out.println("You guessed it!");
            //myplayer.minusHealth()+100;
            myplayer.setHealth(myplayer.getHealth()+100);


        }
        }
        if (counter == 0){
            System.out.println("Out of tries! The word was: " + wordle.getwordleOftheDay());

        }
        System.out.println(myplayer.getHealth());
        //System.out.print(counter);
        return (myplayer.getHealth());
        
        }

        /**Dive sim
        *@param name player name
        *@return maxMoney returns money to be counted as points
        */
    public static int Jamygame(String name){
        
//inisalizing items and varables 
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
        items.add(new Item("sharp debris",-10,-50));
        items.add(new Item("trash",-1,-10));
        items.add(new Item("small treaure",0,35));
        items.add(new Item("debris",-5,-10));
        items.add(new Item("gold coin",0,25));
        Item goodCreature = new Item("good Creature", -1,-10);
        Item badCreature = new Item("Creature", -5,-30);
        Item sub = new Item("explosion", -20,-20);        
        Item pirateToken = new Item("token", 10,500);
        System.out.println("Welcome to your journey under the sea! Start by diving and finding treasure.");
        System.out.println("good luck");
        int maxMoney = 0;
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
            
            //add depthg to the users depth and calculates what that means for the player 
            if (user == 1){
                int eventChance = x.nextInt(100)+1;
            //gives the user random events
            if(eventChance <= 10){
                System.out.println("A creature attacked you ");
                System.out.println("Luckily you were able to escape with little damage.");
                JameyPlayer.find(goodCreature);
            }
            else if(eventChance <= 20){
                System.out.println("A creature attacked you ");
                System.out.println("Luckily you were able to escape.");
                JameyPlayer.find(badCreature);
            }
            if(eventChance == 21){
                System.out.println("A submarine nearby imploded!");
                System.out.println("the blast throws you down deeper");
                JameyPlayer.find(sub);
            }
            else if(eventChance == 69){
                System.out.println("you obtained the fortnite pirate token ");
                System.out.println("youve been given all this world has to offer");
                JameyPlayer.find(pirateToken);
            }
                System.out.println("the water darkens");
                currentHealth += x.nextInt(13)+1;
                if (currentHealth > (JameyPlayer.getHealth())){
                    System.out.println("you went too deep");
                    JameyPlayer.reset();
                    playing = false;
                }
                else if(currentHealth == (JameyPlayer.getHealth())){
                    System.out.println("You made it to a shipwreck just before running out of oxygen!");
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
                if (playing && currentHealth > (JameyPlayer.getHealth())){
                    System.out.println("you went too deep");
                    JameyPlayer.reset();
                    playing = false;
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

        if(maxMoney < JameyPlayer.getMoney()){
            maxMoney = JameyPlayer.getMoney();
        }
        System.out.println("Highest score: "+maxMoney);
        System.out.println("would you like to dive ageain");
        System.out.println("1. yes");
        System.out.println("2. no");
        int user = input.nextInt();
        if(user == 2){
            break;
        }
    }
    return maxMoney;
}
  
  
    
public static int Jiyagame(){
    Scanner input = new Scanner(System.in);

System.out.print("Enter your name: ");
String playerName = input.nextLine();

Hangman game = new Hangman(playerName);
game.startGame();

// tests the word class
Word testWord = new Word("apple");

ArrayList<Character> guesses = new ArrayList<>();
guesses.add('a');
guesses.add('p');

System.out.println("testing word class:");

// tests displaying the guessed letters
System.out.println("expected: a p p _ _");
System.out.println("actual: " + testWord.displayWord(guesses));

// tests checking if a letter is in the word
System.out.println("expected: true");
System.out.println("actual: " + testWord.checkLetter('a'));

// tests checking if the word is complete
System.out.println("expected: false");
System.out.println("actual: " + testWord.isComplete(guesses));

// tests the user class
User testUser = new User("yo");

System.out.println("\ntesting user class:");

// tests getting the player's name
System.out.println("expected: yo");
System.out.println("actual: " + testUser.getName());

// tests adding a new guess
System.out.println("expected: yo");
System.out.println("actual: " + testUser.makeGuess('a'));

// tests preventing duplicate guesses
System.out.println("expected: false");
System.out.println("actual: " + testUser.makeGuess('a'));

// tests losing an attempt
testUser.loseAttempt();

System.out.println("expected: 5");
System.out.println("actual: " + testUser.getHealth());

// starts an actual hangman game
System.out.println("\nstarting hangman game!");
return testUser.getHealth();
}

}
