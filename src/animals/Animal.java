package animals;

public class Animal {
    protected String name;
    protected String owner;
    protected int weightInGrammes;

    public Animal(String name, String owner, int weightInGrammes) {
        this.name = name;
        this.owner = owner;
        this.weightInGrammes = weightInGrammes;
    }

    public void makeSound(){
        System.out.println("Generisk dyrelyd");
    }

    public void eat(){
        System.out.println(name + " spiser");
    }
}
