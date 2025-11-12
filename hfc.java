public class hfc {
   public static void main(String[] args) {
      int n = 150 ;
      int m = 250;
      hfc h = new hfc();
      System.out.println(h.hfc_Calculation(n,m));
   }   
   private int hfc_Calculation(int n ,int m)
   {
     while(m!=n)
     {
         if (m > n) {
            m = m - n;
        } else {
            n = n - m;
        }
     }
     return m;
   }
}
