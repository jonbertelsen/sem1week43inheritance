package animals;

public class Cat extends Animal {
    private int lifes;

    public Cat(String name, int lifesLeft, String owner, int weigthInGrammes){
        super(name, owner, weigthInGrammes);
        this.lifes = lifesLeft;
    }

    @Override
    public void makeSound() {
        System.out.println("Meeeeeooooooow");
    }

    public void looseLife(){
        lifes--;
        System.out.println("Katten " + name + " har " + lifes + " liv tilbage");
    }
}
