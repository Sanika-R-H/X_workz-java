class PaymentExecutor {
    public static void main(String[] args) {
        Payment payment = new OnlinePayment();
        payment.process();
    }
}