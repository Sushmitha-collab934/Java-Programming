public class OctalHexa {
    public static void main(String[]args0){
        int oct=26;
        int place=1;
        int dec=0;
        String hexa="";
        char dig[]={'0','1','2','3','4','5','6','7','8','9','A','B','C','D','E','F'};
       
        while(oct>0){
            int rem=oct%10;
            dec=dec+rem*place;
            place=place*8;
            oct=oct/10;
        }
        while(dec>0){
            int rem2=dec%16;
            hexa=dig[rem2]+hexa;
            dec=dec/16;
        }

       
        System.out.println("HexaDecimal of 26:"+hexa);

    }

}



