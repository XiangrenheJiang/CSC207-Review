public class Java_Basic {
    public static void main(String[] args) {
        System.out.println("Hello World!");

        // 1TB = 1024GB
        // 1GB = 1024MB
        // 1MB = 1024KB
        // 1KB = 1024 Bytes
        // 1Bytes = 8 bits

        // Primitive Types(Value Types)
        int a  = 65; // 一个int在系统里面的内大概是4 Bytes, 也就是32 bits, 2^32
        float f = 1;
        double d = 3.14159;
        long l = 100000; // 8 bytes
        boolean b = true;
        char c = 'A';
        short s = 259; // 同样是int, 但是只有2 bytes, 16bits

        int z = s;
        // Type conversion, 259 -> 256 + 2 + 1
        // s -> 在电脑里的存储方法是: 0000 0001 0000 0011
        // z -> 0000 0000 0000 0000 0000 0001 0000 0011 前面全部被0填满

        byte b1 = (byte) s;
        // 往下弄成一个byte, 原来的s: 0000 0001 0000 0011, 现在变成: 0000 0011 8个bits, 1个Byte

        System.out.println(s);
        System.out.println(z);
        System.out.println(b1);

        // Reference Type (Object Type)
        // 装着object的地址
        String s1 = new String("CSC207"); // 只要 = 后面有个new, 它就会创建一个独立的object, 所以s1和s2是不一样的
        String s2 = new String("CSC207");
        String s3 = "CSC207"; // 用双引号"", 叫做String-literal, 它会把里面的东西放进"String pool"的池里面, 等到下次再用                         双引号""的时候, 会先检查池里有没有一样的, 有的话就直接引用那个地址. 和python的string很像
        String s4 = "CSC207";

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);

        System.out.println(s1 == s2); //== 是比较是不是同一个地址
        System.out.println(s1 == s3);
        System.out.println(s3 == s4);

        System.out.println(s1.equals(s2)); // 这个是比较内容是否相等
        System.out.println(s1.equals(s3));
        System.out.println(s3.equals(s4));

        Integer int1 = new Integer(5);
        Integer int2 = 5; // auto-boxing
        int k = int2; // auto-unboxing

        // BABABABABABAB
        // LALALALALALALA


    }
}