class wel
{
    int n;
     static int find(int n)
    { int sum=0;
        while (n>0)
        {
            int r=n%10;
            sum=sum+r;
            n=n/10;
        }
         System.out.println(sum);
        return sum;
    }
 public static void main(String[] args) {
     find(23);

 }}
