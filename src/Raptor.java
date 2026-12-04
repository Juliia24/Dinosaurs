public class Raptor extends Dinosaur implements Dinosaur.Carnivore {

    //private String sound = "Rrrrrr!";
    public Raptor(String name, int health, String sound){
        super(name, health, sound);


    }



    @Override
    public void escape(){
        System.out.println("Раптор "+getName()+" тихо перепрыгнул через забор и крадется сквозь джунгли!");
    }
    @Override
    public void makeSound(){
        System.out.println("Голод раптора составляет "+getSound());
    }

}
