class student
{
    String name;
    int age;
    public void write()
    {
        System.out.println(this.name);
        System.out.println(this.age);
    }
    student()
    {
        System.out.println("constructor called");
    }
}
 
public class std{
    public static void main(String[] args)
   {
    student s1=new student();
    s1.write();
  }
}
