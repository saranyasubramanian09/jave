abstract class Payment {

    abstract void makePayment();

    void paymentSuccess() {
        System.out.println("Payment Successful");
    }
}

class UpiPayment extends Payment {

    void makePayment() {
        System.out.println("Payment through UPI");
    }
}

class CardPayment extends Payment {

    void makePayment() {
        System.out.println("Payment through Debit Card");
    }
}

class Main {

    public static void main(String[] args) {

        UpiPayment upi = new UpiPayment();
        upi.makePayment();
        upi.paymentSuccess();

        System.out.println("----------------");

        CardPayment card = new CardPayment();
        card.makePayment();
        card.paymentSuccess();
    }
}