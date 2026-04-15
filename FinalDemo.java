class FinalDemo {

    public static void main(String[] args) {

        final int x = 10;  // final variable

        System.out.println("Value of x: " + x);

        // Trying to modify final variable
        x = 20;  // ❌ This will cause a compile-time error

        System.out.println("Modified value of x: " + x);
    }
}