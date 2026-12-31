public class BinaryHexa {
    public static void main(String[]args0){
        int bin=1011;
        int place=1;
        int dec=0;
        String hexa="";
        char dig[]={'0','1','2','3','4','5','6','7','8','9','A','B','C','D','E','F'};
        while(bin>0){
            int rem=bin%10;
            dec=dec+rem*place;
            place=place*2;
            bin=bin/10;

        }

        while(dec>0){
            int rem2=dec%16;
            hexa=dig[rem2]+hexa;
            dec=dec/16;

        }
        System.out.println("HexaDecimal (1101):"+hexa);

    }

}
