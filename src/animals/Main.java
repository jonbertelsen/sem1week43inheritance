package animals;

public class Main {
    public static void main(String[] args) {

        // Instantier et dyr (super klasse) og udskriv navn

        Animal animal = new Animal("TestDyr", "Ingen", 0);
        animal.makeSound();
        animal.eat();

        // Instantier en hund og udskriv navn + lyd

        Dog ozzy = new Dog("Ozzy", "Jon", 21000);
        ozzy.makeSound();
        ozzy.eat();
        ozzy.fetch();

        // Instatier en kat med 9 liv og træk et fra

        Cat pelle = new Cat("Rødmand", 9, "Anders", 4000);
        pelle.looseLife();
        pelle.makeSound();

        Clinic clinic = new Clinic();
        clinic.addAnimal(ozzy);
        clinic.addAnimal(pelle);
        clinic.printPatients();
    }
}
