public class T_rex extends Dinosaur{
    public T_rex(String name, int health) {
        super(name, health);
    }
    @Override
    public void escape(){
        System.out.println("Т-Рекс "+getName()+" с ревом проломил бетонную стену головой!");
    }
    public void Hunger(){
        System.out.println("Голот Т-Рекса составляет "+getHunger());
    }
}
