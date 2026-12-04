import java.util.ArrayList;
import java.util.Collections;
import java.util.InputMismatchException;
import java.util.Scanner;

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
        try{
        chooseGame=scanner.nextInt();
        }catch(InputMismatchException ex){
            chooseGame=0;
        }
        switch(chooseGame){
            
            case 1: score+=oomfBrawl(name); break;
            case 2: score+=gensisgame();break;
            case 3: score+=Jamygame();break;
            case 4: score+=Jiyagame();break;
            default: System.out.print("Not a game lol");
        }
        System.out.println("Score: "+score);
        System.out.println("Continue playing? 1 Yes 2 No");
        try{
        chooseGame=scanner.nextInt();
        }catch(InputMismatchException ex){
            System.out.println("Input a number");
            chooseGame=0;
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
    public static int Jamygame(){
        return 1;
    }
    public static int Jiyagame(){
        return 1;
    }
}