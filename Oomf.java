/**
 * 
 * Oomf
 */
//Anna
//AI generated bare bones getters, setters, and constructors using chatGPT
import java.util.ArrayList;

public class Oomf extends Person {

    private String name;
    private ArrayList<String> dialogue;
    private boolean oomfed;

    public Oomf() {
    }

    public Oomf(String name, ArrayList<String> dialogue) {
        super(name);
        this.dialogue=dialogue;
        this.oomfed=false;
        //figure out health stuff
        
    }

    @Override
    public String getName() {
        return this.name+" oomf";
    }

    public void setName(String name) {
        super.setName(name);
    }

    public ArrayList<String> getDialogue() {
        return this.dialogue;
    }

    public void setDialogue(ArrayList<String> dialogue) {
        this.dialogue = dialogue;
    }

    public void printDialogue() {
        
    }

    public void switchOomfed() {
        if(oomfed){oomfed=false;}else{oomfed=true;}
    }

    public Boolean getOomfed() {
        return oomfed;
    }
}