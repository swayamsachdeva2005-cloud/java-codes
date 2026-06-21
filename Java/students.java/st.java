import java.util.Scanner;
class base{
    String name;
    int marks;
    int rollno;

    void assign(String name,int marks,int rollno)
    {
        this.name=name;
        this.marks=marks;
        this.rollno=rollno;
    }
    void display()
    {
        System.out.println(name);
        System.out.println(marks);
        System.out.println(rollno);
    }
}
class st{
    public static void main(String[] args) {
        base s1=new base();
        Scanner var1=new Scanner(System.in);
        System.out.println("enter name");
        String s=var1.nextLine();
        System.out.println("enter marks");
        int r=var1.nextInt();
        System.out.println("enter rollno");
        int t=var1.nextInt();
        s1.assign(s,r,t);
        s1.display()

    }
}