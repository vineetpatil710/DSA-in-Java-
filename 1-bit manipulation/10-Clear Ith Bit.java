class HelloWorld {
    public static int ClearIthBit(int n,int i){
        int bitMask=~(1<<i);
        //~ this function is used for reversing the binary
        return n & bitMask;
    }
    public static void main(String[] args) {
        //10 in binary is 1010
        System.out.println(ClearIthBit(10,3));
    }
} 