public class OctalDec{
    public static void main(String[]args){
        int n=26;
        int place=1;
        int dec=0;
        while(n>0){
            int rem=n%10;
            dec=dec+rem*place;
            place=place*8;
            n=n/10;
        }
        System.out.println("Decima number of(26):"+dec);
    }
}