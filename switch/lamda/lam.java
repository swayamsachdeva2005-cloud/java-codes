interface x
{
    void hlo(int x);
}
class lam
{
    public static void main(String[] args) {
        x s1=(x)->{
            System.out.println("hello");
        };
        s1.hlo(3);
    }
}