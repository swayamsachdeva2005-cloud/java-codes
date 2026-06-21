

class student{
    String name;
    int rollno;
    int marks;
     
    void get()
    {
        name="sam";
        rollno=12;
        marks=90;
    }
     String avg()
    {
        if (marks >= 90)
        {
            return "A";
        }
        else if(marks>80)
        {
            return "B";
        }
        else
        {
            return "c";
        }
    }
    void display(String r)
    {
        System.out.println(r);
    }
}
 
class tata{
    public static void main(String args[]) {
        student s1=new student();
        s1.get();
        String k = s1.avg();
        s1.display(k);

    }
}
