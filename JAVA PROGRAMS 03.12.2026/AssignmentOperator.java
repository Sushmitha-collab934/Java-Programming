public class AssignmentOperator{
    public static void main(String[] args){
        int a = 20;
        int c = 45; //assignment operator(=)

        System.out.println(a+=c);//a=a+c a=65
        System.out.println(a-=c);//a=a-c  a =20
        System.out.println(a*=c);//a=a*c  a=900
        System.out.println(a/=c);//a=a/c 900/45 = 20
        System.out.println(c%a);//c=c%a 45%20 = 5


        int b =5;
        int d=6;        
        System.out.println(d&=b);//d=d&b (AND) 4
        System.out.println(b|=5); // b = 5|5(OR) 5
        System.out.println(b^=7);//b=5^7(XOR) 2

        int x=5;
        System.out.println(x>>=3);//x =x>>3(right shift) 
        // x =number ,n=position  x/2^n = 5/2^3=0
        int y=5;
        System.out.println(y<<=3);//y =y<<3(Left Shift)
        // y*2^n 5*2^3 = 5*8=40

                                           

    }

}