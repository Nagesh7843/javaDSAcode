
public class function_overriding {

    public static void main(String[] args) {
        func_overriding sumation = new func_overriding();
        System.out.println(sumation.sum(1, 2));
        System.out.println(sumation.sum((float) 1.2, (float) 1.5));
        System.out.println(sumation.sum(1, 4, 6));

    }
}

class func_overriding {

    int sum(int a, int b) {
        return a + b;
    }

    float sum(float a, float b) {
        return a + b;
    }

    int sum(int a, int c, int b) {
        return a + c + b;
    }

}
