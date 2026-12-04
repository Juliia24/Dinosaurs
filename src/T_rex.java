public class T_rex extends Dinosaur implements Dinosaur.Carnivore {
    public T_rex(String name, int health, String sound) {
        super(name, health, sound);
    }
    @Override
    public void escape(){
        System.out.println("Т-Рекс "+getName()+" с ревом проломил бетонную стену головой!");
    }
    public void makeSound(){
        System.out.println("Голот Т-Рекса составляет "+getSound());
    }
}
