class Program5 {
    int l,b;
    Program5(int l,int b){this.l=l;this.b=b;}
    void calc(){
        System.out.println("Area="+(l*b)+", Perimeter="+(2*(l+b)));
    }
    public static void main(String[] args){
        Program5 r=new Program5(5,4); r.calc();
    }
}