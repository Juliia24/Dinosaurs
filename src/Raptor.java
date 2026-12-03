public class Raptor extends Dinosaur{

    public Raptor(String name, int health){
        super(name, health);

    }
    @Override
    public void escape(){
        System.out.println("Раптор "+getName()+" тихо перепрыгнул через забор и крадется сквозь джунгли!");
    }
    @Override
    public void Hunger(){
        System.out.println("Голод раптора составляет "+getHunger());
    }

}
