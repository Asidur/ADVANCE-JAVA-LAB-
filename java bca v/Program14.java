class BankAccount14{
    private int accNo; private double bal;
    void set(int a,double b){accNo=a;bal=b;}
    int getAccNo(){return accNo;}
    double getBal(){return bal;}
}
class Program14{
    public static void main(String[] args){
        BankAccount14 b=new BankAccount14();
        b.set(101,5000);
        System.out.println(b.getAccNo()+" "+b.getBal());
    }
}