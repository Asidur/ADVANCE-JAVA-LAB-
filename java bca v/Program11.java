class Shape11 { void area(){System.out.println("Shape");} }
class Circle11 extends Shape11 { void area(){System.out.println("Circle Area");} }
class Triangle11 extends Shape11 { void area(){System.out.println("Triangle Area");} }
class Rectangle11 extends Shape11 { void area(){System.out.println("Rectangle Area");} }
class Program11 {
    public static void main(String[] args){
        Shape11 s=new Circle11(); s.area();
        s=new Triangle11(); s.area();
        s=new Rectangle11(); s.area();
    }
}