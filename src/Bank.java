public class Bank {
    String bankName = "ABC Bank";
    static double rate = 5;

    // Static nested class
    static class InterestCalculator {

        static double simpleInterest(double p, double t) {
            System.out.println("Rate of Interest: " + rate);
            return (p * rate * t) / 100;
        }
    }

    public static void main(String[] args) {

        double principal = 1000;
        double time = 2;

        double si = InterestCalculator.simpleInterest(principal, time);
        System.out.println("Simple Interest = " + si);
    }
}
