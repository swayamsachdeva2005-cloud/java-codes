class sd{
    String name;
    int marks;
    void display()
    {
        System.out.println(name);
         System.out.println(marks);
    }
}
class stds{
    public static void main(String[] args) {
        sd s1=new sd();
        sd s2=new sd();
        s1.name="ram";
        s1.marks=34;
         s2.name="rashm";
        s2.marks=44;
        s1.display();
        s2.display();

    }
}