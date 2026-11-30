public class Task25 {
    void processPayment(String paymentAmount) {
        try {
            double amount = Double.parseDouble(paymentAmount);
            System.out.println("Converted payment amount: " + amount);
        } catch (NumberFormatException e) {
            System.out.println("Invalid payment amount");
        }
    }
    public static void main(String[] args) {
        Task25 payment = new Task25();
        payment.processPayment("2500");
        payment.processPayment("1500.50");
        payment.processPayment("abc");
        payment.processPayment("25xyz");
    }
}