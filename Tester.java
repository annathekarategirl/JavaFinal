import java.util.ArrayList;
import java.util.Scanner;
import java.util.Collections;
//Anna tester; feel free to make your own testing file!
public class Tester{
    public static void main(String[] args) {
    oomfBrawl();
    
    }

    public static void oomfBrawl(){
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
        System.out.println("Enter name");
        String name=scanner.nextLine();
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
            while(choiceFO!=1&&choiceFO!=2){
                choiceFO=scanner.nextInt();
                System.out.println("1 or 2");
            }
            if(choiceFO==1){
                player.setHappiness(player.getHappiness()-25);
                player.fight(currentOomf);
                continue;
            }else if(choiceFO==2){
                currentOomf.printDialogue();
                player.setHappiness(player.getHappiness()+25);
            }
            System.out.print("Now that you got to know them, are you going to fight them? (1: yes, 2: no)");
            choiceFO=scanner.nextInt();
            switch(choiceFO){
                case 1: player.setHappiness(player.getHappiness()-50);player.fight(currentOomf);continue;
                case 2: player.setHappiness(player.getHappiness()+25);System.out.println("Yay you have a friend!");continue;//Do happiness points somewhere
                default: System.out.println("Your ");continue;//error handling eventually
            }
        }
        player.ending();
    }
}