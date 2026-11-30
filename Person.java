/**
 * 
 * Person
 */
//Anna
//AI generated bare bones getters, setters, and constructors using ChatGPT
public class Person implements Comparable<Person> {

    private String name;

    public Person() {
    }

    public Person(String name) {
        this.name = name;
    }

    @Override
    public int compareTo(Person person) {
        return 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
    }
}