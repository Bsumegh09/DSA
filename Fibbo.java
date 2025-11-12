class Fibbo
{
    public static void main(String[] args) {
        int n =10;
        for(int i=0;i<n;i++)
        {
            System.out.print(fibbon(i) + " ");
        }
        System.out.println();
    }
    public  static int fibbon(int n)
    {   if(n<=1) // base condition
        return n;
        return fibbon(n-1)+fibbon(n-2);
        
    }
}