/*
->Write a Java program to create an abstract class Animal with abstract methods eat() and sleep(). Create subclasses Lion, Tiger, and Deer that extend the Animal class and implement the eat() and sleep() methods differently based on their specific behavior.

->Write a Java program where the "Lion" subclass includes a method to simulate a roar.

->Write a Java program where the "Deer" subclass adds a method to simulate grazing behavior.

->Write a  Java program where the "Animal" class has a method to track migration patterns.

->Write a Java program where the "Tiger" subclass includes a method to simulate swimming behavior.
*/
import java.util.*;

public class Main{

    public static void main(String args[]){

        Lion l1 = new Lion();
        l1.eat();
        l1.sleep();
        l1.roar();

        Tiger t1 = new Tiger();
        t1.eat();
        t1.sleep();
        t1.swim();

        Deer d1 = new Deer();
        d1.eat();
        d1.sleep();
        d1.graze();

        d1.trackMigration("Forest", "Grassland");
        d1.trackMigration("Grassland", "Mountain");
        d1.trackMigration("Mountain", "Forest");

        d1.showMigrationPatterns();
        
    }
}

abstract class Animal{

    private final ArrayList<String> migrationPatterns;
    
    public abstract void eat();
    public abstract void sleep();

    public Animal(){

        migrationPatterns = new ArrayList<String>();
    }

    public void trackMigration(String from, String to){

        String record =  from +"->"+ to;

        this.migrationPatterns.add(record);
    }

    public void showMigrationPatterns(){

        if(this.migrationPatterns.isEmpty()){

            System.out.println("No Migration Recorded");
            return;
        }
        
        for(String record : this.migrationPatterns){

            System.out.println(record);
        }
    }
}

class Lion extends Animal {

    @Override
    public void eat(){
        System.out.println("Lion eats meat");
    }

    @Override
    public void sleep(){
        System.out.println("Lion sleeps in the shade");
    }

    public void roar(){
        System.out.println("Lion roars: ROARRR!");
    }
}

class Tiger extends Animal {

    @Override
    public void eat(){
        System.out.println("Tiger hunts its prey");
    }

    @Override
    public void sleep(){
        System.out.println("Tiger sleeps in dense vegetation");
    }

    public void swim(){

        System.out.println("Tiger is Swimming");
    }
}

class Deer extends Animal {

    @Override
    public void eat(){
        System.out.println("Deer eats grass and leaves");
    }

    @Override
    public void sleep(){
        System.out.println("Deer sleeps in sheltered areas");
    }

    public void graze(){
        System.out.println("Graze on grass");
    }
}
