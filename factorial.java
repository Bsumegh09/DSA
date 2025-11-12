public class factorial {
    private int facto(int n)
    {
        if(n ==0 || n==1) return 1;
        return n*facto(n-1);
    }
    public static void main(String[] args) {
        int n =6;
        factorial f = new factorial();
        System.out.println(f.facto(n));
    }
}
