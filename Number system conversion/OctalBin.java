public class OctalBin {
    public static void main(String[]args){
         int oct=26;
         int place=1;
         int dec=0;
         while(oct>0){
            int rem=oct%10;
            dec=dec+rem*place;
            place=place*8;
            oct=oct/10;
         }

         String bin="";
         while(dec>0){
             int rem2=dec%2;
             bin=rem2+bin;
             dec=dec/2;
         }
         System.out.println("Binary number of 26:"+bin);
    }

}
