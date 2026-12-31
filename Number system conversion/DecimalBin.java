public class DecimalBin{
    public static void main(String[]args){
        int n=13;
        String binary="";
        while(n>0){
            int rem=n%2;
            binary=rem+binary;
            n=n/2;
        }
        System.out.println("Binary of 13:"+binary);
    }
}