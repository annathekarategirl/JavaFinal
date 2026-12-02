/**
 * 
 * Person
 */
//Anna
//AI generated bare bones getters, setters, and constructors using ChatGPT

//MAKE THIS AN INTERFACE
public class Person extends generalAbstract implements Comparable<Person>,generalInterface {

    private String name;
    protected int health;

    public Person() {
    }

    public Person(String name) {
        this.name = name;
        this.health=100;
    }

    @Override
    public int compareTo(Person person) {
        if((this.getName()+" oomf").equals(person.getName())){
            return 1;
        }
        else{return 0;}
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name=name;
    }
    public int getHealth(){
        return this.health;
    }
    public void setHealth(int num){
        this.health=num;
    }
    public void minusHealth(int num){
        this.health-=num;
    }
}