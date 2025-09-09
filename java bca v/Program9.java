class Animal9 { void sound(){System.out.println("Animal sound");} }
class Dog9 extends Animal9 { void sound(){System.out.println("Bark");} }
class Cat9 extends Animal9 { void sound(){System.out.println("Meow");} }
class Cow9 extends Animal9 { void sound(){System.out.println("Moo");} }
class Program9 {
    public static void main(String[] args){
        Animal9 a=new Dog9(); a.sound();
        a=new Cat9(); a.sound();
        a=new Cow9(); a.sound();
    }
}