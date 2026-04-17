public class AdditionJNI {

    // declare native method
    public native int add(int a, int b);

    // load the shared library
    static {
        System.loadLibrary("addition");
    }
    public static void main(String[] args) {
        AdditionJNI obj = new AdditionJNI();
        int result = obj.add(2, 3);
        System.out.println("Result from C: " + result);
    }
}