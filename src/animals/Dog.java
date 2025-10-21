package animals;

public class Dog extends Animal {

    public Dog(String name, String owner, int weightInGrammes){
        super(name, owner, weightInGrammes);
    }

    @Override
    public void makeSound(){
        System.out.println("Wooof");
    }

    public void fetch(){
        System.out.println(name + " henter en pind");
    }

}
