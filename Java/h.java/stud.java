class id{
    String name;
    int rollno;
    int marks;

    id(String name, int rollno,int marks)
    {
        this.name=name;
        this.rollno=rollno;
        this.marks=marks;
    }
    String avg()
    {
        if(marks>=90)
        {
            return "A";
        }
        else{
            return "aavg";
        }
    }
   void display(String p)
   {
     System.out.println(p);
   }
}
class stud{
    public static void main(String[] args) {
        id s1 = new id("sam",23, 98);
        String p=s1.avg();
        s1.display(p);


    }
}