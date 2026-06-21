class bj
{
    void jk( int i,int k)
    {
        try {
            int p=i%k;
            System.out.println(p);
        } 
        catch (Exception e) {
            System.out.println("arithmetic error");
        }
    }
}
class rp
{
    public static void main(String[] args) {
        bj r= new bj();
        r.jk(3,0);
    }
}