package oops;


interface Animal{
    void sound();
}

class Dog implements Animal{
    public void sound(){
        System.out.println("Bark");
    }
}

class Cat implements Animal{
    public void sound(){
        System.out.println("Meow");
    }
}

public class interfacee {
    public static void main(String[] args) {
        Animal a;
        a=new Dog();
        a.sound();

        a=new Cat();
        a.sound();
        }
    
}
