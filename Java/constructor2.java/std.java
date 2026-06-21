class student
{
    String name;
    int age;

    public void write()
    {
        System.out.println(this.name);
        System.out.println(this.age);
    }

    student(String name,int age)
    {
        this.name=name;
        this.age=age;
    }
}

public class std
{
    public static void main(String[] args)
    {
        student s1=new student("sam",14);
        s1.write();

    }
}