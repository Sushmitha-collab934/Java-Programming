public class BinaryOctal {
    public static void main(String[]args){
        int binary=1101;
        int place=1;
        int dec=0;
        String oct="";
        //binary - dec
        while(binary>0){
            int rem=binary%10;
            dec=dec+rem*place;
            place=place*2;
            binary=binary/10;

        }
        //dec-oct
        while(dec>0){
            int rem2=dec%8;
            oct=rem2+oct;
            dec=dec/8;
            

        }

        
        
        System.out.println("Octal number of(1101):"+oct);
    }

}
