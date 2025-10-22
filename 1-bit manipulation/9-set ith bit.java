//this code help to know the n th is 0 or 1
class HelloWorld {
    public static int  grtIthBit(int n,int i){
        int bitMask = 1<<i;
        if ((n & bitMask)==0) {
            //if n th number is 0 return 0
            return 0;
        }else{
            //if n th number is 1 return 1
            return 1;
        }
    }
    public static void main(String[] args) {
        //10 in binary is 1010
        System.out.println(grtIthBit(10,2));
    }
}