

public class Food {
    //private Weapon[] weapons;   //массив оружия
    //private int currentWeaponIndex;   //какое оружие
    //food
    private int meat = 30;
    /*public Security(Weapon[] weapons){
        this.weapons=weapons;
        this.currentWeaponIndex=0;
    }*/
    public void integrityCheck(Dinosaur[] zoo){
        for (int i=0; i<zoo.length; i++){
            if (zoo[i]!=null) {
                zoo[i].makeSound();
                zoo[i].escape();
               // Weapon currentWeapon=weapons[currentWeaponIndex];
                //currentWeapon.howDamage();
                int currentHealth = zoo[i].getHealth();
                int newHealth = currentHealth+meat;
                zoo[i].setHealth(newHealth);
                System.out.println("Остаток здоровья у беглеца: "+zoo[i].getHealth());
                //currentWeaponIndex=(currentWeaponIndex+1)%weapons.length;
            }
        }
    }

}
