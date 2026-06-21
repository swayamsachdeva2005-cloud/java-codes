abstract class hlo{
abstract void h1();
}
class hi extends hlo
{
void h1(){
System.out.println("hello");
}
}
class ki{
public static void main(String[] args)
{
hi s1=new hi();
s1.h1();
}}