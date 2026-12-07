/**
 * 
 * Oomf
 */
//Anna
//AI generated bare bones getters, setters, and constructors using chatGPT
// I have only used resources indicated that are allowable.
//The work submitted is my, and only my work.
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

    public void printDialogue() {
        for(int i=0; i<dialogue.length;i++){
            System.out.print(dialogue[i]);
            String input=scanner.nextLine();
        } switchOomfed();
    }

    public void switchOomfed() {
        if(oomfed){oomfed=false;}else{oomfed=true;}
    }

    public Boolean getOomfed() {
        return oomfed;
    }
}