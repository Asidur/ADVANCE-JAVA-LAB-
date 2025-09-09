class Calculator10 {
    int multiply(int a,int b){return a*b;}
    double multiply(double a,double b){return a*b;}
    public static void main(String[] args){
        Calculator10 c=new Calculator10();
        System.out.println(c.multiply(3,4));
        System.out.println(c.multiply(2.5,4.5));
    }
}