//Type Conversion
//
// Datatype	Bits Acquired In Memory 
// boolean	1
// byte	    8 (1 byte)
// char	    16 (2 bytes)
// short	16(2 bytes)
// int	    32 (4 bytes)
// long	    64 (8 bytes)
// float	32 (4 bytes)
// double	64 (8 bytes)
//way to storing the data
//byte --> short--> int -->float --> long --> double 
class HelloWorld {
    public static void main(String[] args) {
        // Type Conversion
        // means int can store in float only
        // float can not store in int
        // a is int and b is float
        int a = 234;
        // we can store int in float
        float b = a;
        System.out.println(b);

        // in this code we are trying to store float in int
        // it is not possible to java because of data loss
        // float c = 435.43;
        // int d = c;
        // System.out.println(d);
    }
}