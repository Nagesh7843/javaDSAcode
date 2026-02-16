public class bitmanuplation_in_java {
    public static void main(String[] args) {
        int num = 90;
        int bitMask = 1;
        if ((num & bitMask) == 1) {
            System.out.println("Odd Number");
        } else {
            System.out.println("Even Number");
        }
        main();
        System.out.println(getbit(10,3));
        System.out.println(setbit(10,2));
        System.out.println(clearithbit( 10 ,1));
        System.out.println(updateIthbit(10,2,1));
        System.out.println(clearlastibit(15,2));
        System.out.println(clearrnageofbit(10,2,3));
        System.out.println(ispweroftwo(16));
    }

    public static void main(){
        System.out.println((5>>2));//binary right shift
        System.out.println((5<<2));//binary left shift
    }

    public static int getbit(int n , int i ){
        int bitMask = 1<<1;
        if((n & bitMask) == 0){
            return 0;
        }else {
            return 1;
        }
        }

        public static int setbit(int n , int i){
        int bitmask = 1<<i;
        return n | bitmask;
        }

        public static int clearithbit(int n , int i){
        int bitMask = ~(1<<i);
        return n & bitMask;
        }

        public static int updateIthbit(int n , int i , int newbit){
        if(newbit == 0){
            clearithbit(n,i);
        }else{
            setbit(n,i);
        }

        n = clearithbit(n,i);
        int Bitmask = 1<<i;
        return n | Bitmask;
        }

        public static int clearlastibit(int n , int i){
        int bitmask = (~0)<<i;
        return n & bitmask;
        }

        public static int clearrnageofbit(int n , int i , int j){
        int a = (~(0)<<(j+1));
        int b = (1<<i)-1;
        int bitmask = a|b;
        return  n & bitmask;
        }

        public static boolean ispweroftwo(int n ){
        return (n & (n-1)) ==0;
    }
    
    }


// This program checks if a number is odd or even using bit manipulation in Java.