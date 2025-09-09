interface Drawable15{ void draw(); }
class Circle15 implements Drawable15{ public void draw(){System.out.println("Circle");} }
class Square15 implements Drawable15{ public void draw(){System.out.println("Square");} }
class Program15{
    public static void main(String[] args){
        Drawable15 d=new Circle15(); d.draw();
        d=new Square15(); d.draw();
    }
}