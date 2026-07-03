package Main;
public class MysteryDemo {
    static int mystery() {

        try {
            System.out.println("A");
            return 1;

        } catch (Exception e) {
            System.out.println("B");
            return 2;

        } finally {
            System.out.println("C");
            return 3;
        }
    }
    public static void main(String[] args) {

        int result = mystery();
        System.out.println(result);

    }
}


