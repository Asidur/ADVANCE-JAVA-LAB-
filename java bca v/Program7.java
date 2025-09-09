class Person7 { String name; int age; }
class Teacher7 extends Person7 {
    String subject; double salary;
    Teacher7(String n,int a,String s,double sal){
        name=n; age=a; subject=s; salary=sal;
    }
    void show(){System.out.println(name+" "+age+" "+subject+" "+salary);}
    public static void main(String[] args){
        Teacher7 t=new Teacher7("Ravi",30,"Math",50000); t.show();
    }
}