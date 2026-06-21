interface x
{
    void show();
    default void help()
    {
        System.out.println("welcome guys");
    }
    static void hell()
    {
        System.out.println("jk");
    }
}
class p implements x{
      show() {
         {
            System.out.println("jk02");
         }
     }
}