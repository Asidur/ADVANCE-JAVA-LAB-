class Program6 {
    double toF(double c){return (c*9/5)+32;}
    double toC(double f){return (f-32)*5/9;}
    public static void main(String[] args){
        Program6 t=new Program6();
        System.out.println("30C = "+t.toF(30)+"F");
        System.out.println("86F = "+t.toC(86)+"C");
    }
}