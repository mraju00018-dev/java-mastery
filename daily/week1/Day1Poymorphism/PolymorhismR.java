package daily.week1.Day1Poymorphism;
// Runtime Polymorphism !
class Animal{
    public void sound(){
        System.out.println("Animal sound :#### ");
    }
}
class Cat extends Animal{
    @Override
    public void sound(){
        System.out.println("Cat sound: meow");
    }
}
class Dog extends Animal{
    @Override
    public void sound(){
        System.out.println("Dog sound : Bark");
    }
}
public class PolymorhismR {
    public static void main(String[] args) {
        Animal ani = new Animal();
        ani.sound(); 

        ani = new Cat();
        ani.sound();

        ani = new Dog();
        ani.sound();
    }
}
