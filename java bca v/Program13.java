abstract class Appliance13{ abstract void start(); }
class Fan13 extends Appliance13{ void start(){System.out.println("Fan Started");} }
class WashingMachine13 extends Appliance13{ void start(){System.out.println("WM Started");} }
class Program13{
    public static void main(String[] args){
        Appliance13 a=new Fan13(); a.start();
        a=new WashingMachine13(); a.start();
    }
}