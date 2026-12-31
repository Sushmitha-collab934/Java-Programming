public class DecimalHexa{
    public static void main(String[]args){
        int n=10;
        String hex="";
        char dig[]={
            '0','1','2','3','4','5','6','7','8','9','A','B','C','D','E','F'};
    
        while(n>0){
            int rem =n%16;
            hex=dig[rem]+hex;
            n=n/16;
        
        }
        System.out.println("Hexadecimal of 10:"+hex);
    }
}
