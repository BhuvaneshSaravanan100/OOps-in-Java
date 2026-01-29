package oops;



abstract class Animal{
    abstract void sound();
    void sleep(){
        System.out.println("sleeping");
    }
}


class Dog extends Animal{
    void sound(){
        System.out.println("Bark");
    }
}
public class abstractMethod {
    public static void main(String[] args) {
        Animal a= new Dog();
        a.sound();
        a.sleep();
    }
    
}
