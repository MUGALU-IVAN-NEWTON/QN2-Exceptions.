

public class Main {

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

    static int risky(int x) {
        try {
            if (x == 0) throw new ArithmeticException();
            return 10 / x;
        } catch (ArithmeticException e) {
            System.out.println("caught");
            return -1;
        } finally {
            System.out.println("done");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== PART A: MYSTERY EXECUTION ===");
        System.out.println(mystery());
        System.out.println();

        System.out.println("=== PART B: RISKY EXECUTION ===");
        System.out.println("Testing risky(0):");
        int res0 = risky(0);
        System.out.println("Returned: " + res0);
        System.out.println();

        System.out.println("Testing risky(2):");
        int res2 = risky(2);
        System.out.println("Returned: " + res2);
        System.out.println();

        System.out.println("=== PART C: CUSTOM CHECKED EXCEPTION VALIDATION ===");
        PaymentSystem ps = new PaymentSystem();
        try {
            System.out.println("Attempting to withdraw UGX 60000...");
            ps.withdraw(60000.0);
        } catch (InsufficientFundsException e) {
            System.out.println("Caught Custom Exception: " + e.getMessage());
        }
        System.out.println();

        System.out.println("=== PART D: TRY-WITH-RESOURCES VALIDATION ===");
        ResourceHandler rh = new ResourceHandler();
        rh.readFile();
    }
}