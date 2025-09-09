class Person8 { Person8(){System.out.println("Person");} }
class Employee8 extends Person8 { Employee8(){System.out.println("Employee");} }
class Manager8 extends Employee8 { Manager8(){System.out.println("Manager");} }
class Program8 {
    public static void main(String[] args){ new Manager8(); }
}