class Program4 {
    String name; int id; int marks;
    void input(String n,int i,int m){name=n;id=i;marks=m;}
    void display(){System.out.println(name+" "+id+" "+marks);}
    public static void main(String[] args){
        Program4 s=new Program4(); s.input("Ravi",101,85); s.display();
    }
}