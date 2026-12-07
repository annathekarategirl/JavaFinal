/**
 * 
 * Person
 */
//Anna
//AI generated bare bones getters, setters, and constructors using ChatGPT

/*Our group has only used resources indicated below that are allowable. Any use of AI followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. 
Anna M
Genesis I
Jamey B
Jiya M
12/7/2026*/

public class Person extends generalAbstract implements Comparable<Person> {

    private String name;
    protected int health;

    public Person() {
    }

    public Person(String name, int health) {
        this.name = name;
        this.health=health;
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