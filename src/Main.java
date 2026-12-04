//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
      Dinosaur[] island = new Dinosaur[3];
      island[0] = new Raptor("Альфа", 50, "Rrrr!");
      island[1] = new Raptor("Бета", 60, "Rrrr!");
      island[2] = new T_rex("Рекси", 90, "Rrrr!");
      Scanner in = new Scanner(System.in);

      while (true) {
        System.out.println("В клетках находятся "+island.length+" динозавров");
        System.out.println("Кого покормить? Нажмите цифру или 0 для выхода");
        int s = in.nextInt();
        if (s==0){
          break;
        } else if (s>=1 && s<=island.length) {
          island[s-1].feed();
        }else {
          System.out.println("Такого динозавра нет");
        }

        //Weapon[] weapons = new Weapon[2];
        //weapons[0] = new Pistol(30);
        //weapons[1] = new Shok(10);

        Food guard = new Food();
        guard.integrityCheck(island);

      }
    }
}