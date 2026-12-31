public class BinaryDec {
     public static void main(String[]args){
       int n=1011;
       int place=1;
       int dec=0;
       while(n>0){
         int rem=n%10;
         dec=dec+rem*place;
         place=place*2;
         n=n/10;

       }
       System.out.println("Decimal number (1011):"+dec);

     }
}
