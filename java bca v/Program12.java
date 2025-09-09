class Animal12{}
class Dog12 extends Animal12{}
class Cat12 extends Animal12{}
class Program12{
    public static void main(String[] args){
        Animal12 a=new Dog12();
        System.out.println(a instanceof Dog12);
        System.out.println(a instanceof Cat12);
    }
}