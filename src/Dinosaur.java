public abstract class Dinosaur {
    private String name;
    private int health;
    private int hunger;
    private String sound;
    public Dinosaur(String name, int health, String sound){
        this.name = name;
        this.health = health;
        this.hunger = 0;
        this.sound=sound;
    }
    public String getName(){ //получение имени динозавра
        return this.name;
    }
    public int getHunger(){return this.hunger;}

    public void setHunger(int hunger){
        if (hunger<0){
            System.out.println("Ошибка");
        }
    }
    public int getHealth(){ //получение здоровья динозавра
        return this.health;
    }

    public String getSound() {
        return sound;
    }
    public void setHealth(int health){
        if (health<=0){
            this.health=0;
            System.out.println("Динозавр мертвее мерствого"); //тут выведение ошибки, что так нельзя
        }else {
            this.health=health;
        }

    }
    public int feed(){
        System.out.println(name+" покормлен");
        return this.hunger;
    }
    public abstract void escape(); //передвижение динозавров
    public abstract void makeSound();

    interface Carnivore{

    }
    interface Herbivore{

    }
}
