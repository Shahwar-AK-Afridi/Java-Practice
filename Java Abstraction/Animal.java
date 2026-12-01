/*
->Write a Java program to create an abstract class Animal with an abstract method called sound(). Create subclasses Lion and Tiger that extend the Animal class and implement the sound() method to make a specific sound for each animal.

->Write a Java program where the "Lion" subclass includes a method to display its hunting behavior.

->Write a Java program where the "Tiger" subclass adds an attribute for stripe count and a method to display it.

->Write a Java program where the "Animal" class includes an attribute for habitat, and subclasses define specific habitats.

->Write a Java program where the "Animal" class has a lifespan attribute, and subclasses override it based on species.
*/
import java.util.*;

public class Main{

    public static void main(String args[]){

        Lion l1 = new Lion("Jungle");
        l1.sound();
        l1.hunt();
        System.out.println(l1.getHabitat());
 
        Tiger T1 = new Tiger("Forest");
        T1.sound();
        System.out.println(T1.getHabitat());
        System.out.println(T1.getStripeCount());
        
    }
    
}

abstract class Animal{

    private String habitat;
    private int lifeSpan;

    public abstract void sound();
    
    public Animal(String habitat, int lifeSpan){

        this.habitat = habitat;
        this.lifeSpan = lifeSpan;
        
    }

    public Animal(Animal other){

        this(other.habitat, other.lifeSpan);
    }

    public String getHabitat(){

        return this.habitat;
    }
    
    public int getLifeSpan(){

        return this.lifeSpan;
    }
}

class Lion extends Animal{

    public Lion(String habitat){

        super(habitat, 20);    
    }

    public Lion(Lion other){

        super(other);
    }
    
    @Override
    public void sound(){

        System.out.println("Bhao Bhao");
    }

    public void hunt(){

        System.out.println("Lion is hunting");
    }
    
}

class Tiger extends Animal{

    private int stripeCount;
    Random rand = new Random();
    
    public Tiger(String habitat){
        
        super(habitat, 16);
        this.stripeCount = rand.nextInt(20) + 1;
        
    }

    public Tiger(Tiger other){

        super(other);
        this.stripeCount = other.stripeCount;
    }

    public int getStripeCount(){

        return this.stripeCount;    
    }
    
    @Override
    public void sound(){

        System.out.println("Meow Meow");
    }
}
