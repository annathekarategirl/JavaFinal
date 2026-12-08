/**
 * 
 * Oomf
 */
//Anna
//AI generated bare bones getters, setters, and constructors using chatGPT
/*Our group has only used resources indicated below that are allowable. Any use of AI followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. 
Anna M
Genesis I
Jamey B
Jiya M
12/7/2026*/

/**
    *Oomf is a type of person that you can be friends with or fight
    */
import java.util.ArrayList;
import java.util.Scanner;

public class Oomf extends Person {

    //private String name;
    private String[] dialogue;
    private boolean oomfed;
    Scanner scanner=new Scanner(System.in);
    public Oomf() {
        super();
    }

    public Oomf(String name,int health, String[] dialogue) {
        super(name,health);
        this.dialogue=dialogue;
        this.oomfed=false;
        //figure out health stuff
        
    }
    /**
    *Getters and setters
    *Getters: returns getting value
    *Setters: takes value as param and sets to that param
    */

    @Override
    public String getName() {
        return super.getName()+" oomf";
    }

    public void setName(String name) {
        super.setName(name);
    }

    public String[] getDialogue() {
        return this.dialogue;
    }

    public void setDialogue(String[] dialogue) {
        this.dialogue = dialogue;
    }
/**
    *Loops through dialogue attribute and prints each line after user presses enter
    */
    public void printDialogue() {
        for(int i=0; i<dialogue.length;i++){
            System.out.print(dialogue[i]);
            String input=scanner.nextLine();
        } switchOomfed();
    }
/**
    *Switches oomf to other bool
    */
    public void switchOomfed() {
        if(oomfed){oomfed=false;}else{oomfed=true;}
    }

    public Boolean getOomfed() {
        return oomfed;
    }
}
