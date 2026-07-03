
package Main;

public class RiskyDemo {

    static int risky(int x) {

        try {

            if (x == 0)
                throw new ArithmeticException();

            return 10 / x;

        } catch (ArithmeticException e) {

            System.out.println("caught");
            return -1;

        } finally {

            System.out.println("done");

        }

    }

    public static void main(String[] args) {

        System.out.println("Call: risky(0)");
        int result1 = risky(0);
        System.out.println("Returned: " + result1);

        System.out.println();

        System.out.println("Call: risky(2)");
        int result2 = risky(2);
        System.out.println("Returned: " + result2);

    }

}
