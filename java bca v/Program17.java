class Demo17 {
    private int a=1;
    public int b=2;
    protected int c=3;
    int d=4; // default
    void show(){System.out.println(a+" "+b+" "+c+" "+d);}
}
class Program17{
    public static void main(String[] args){
        Demo17 ob=new Demo17(); ob.show();
        System.out.println(ob.b);
    }
}