class HelloWorld {
    public static int  grtIthBit(int n,int i){
        //10 in binary is (1010)
        int bitMask = 1<<i;//sifting 1 to left side and adding zero by i time 
        if ((n & bitMask)==0) {
            return 0;
        }else{
            return 1;
        }
    }
    public static void main(String[] args) {
        System.out.println(" N bit is "+grtIthBit(10,3));
    }
}
