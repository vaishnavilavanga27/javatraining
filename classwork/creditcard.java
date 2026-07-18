interface Payable {
    void processPayment(double amount);
    String getPaymentDetails();
    void refundPayment(double amount);
}

interface Taxable {
    double calculateTax();
    void generateTaxInvoice();
}

interface Loggable {
    void logActivity(String action);
}

// -------------------- Credit Card Payment --------------------

class CreditCardPayment implements Payable, Taxable, Loggable {

    private String cardNumber;
    private String status = "Pending";
    private double amount;
    private double tax;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public void processPayment(double amount) {
        this.amount = amount;
        status = "Completed";

        System.out.println("Credit Card Payment Successful.");
        logActivity("Paid ₹" + amount + " using Credit Card");
    }

    public String getPaymentDetails() {
        return "Credit Card : " + cardNumber +
                "\nAmount : ₹" + amount +
                "\nStatus : " + status;
    }

    public void refundPayment(double amount) {
        status = "Refunded";

        System.out.println("Refunded ₹" + amount + " to Credit Card.");
        logActivity("Refund Successful");
    }

    public double calculateTax() {
        tax = amount * 0.18;
        return tax;
    }

    public void generateTaxInvoice() {
        System.out.println("Credit Card Tax Invoice");
        System.out.println("Tax = ₹" + tax);
    }

    public void logActivity(String action) {
        System.out.println("Log : " + action);
    }
}

// -------------------- PayPal Payment --------------------

class PayPalPayment implements Payable, Taxable, Loggable {

    private String email;
    private String status = "Pending";
    private double amount;
    private double tax;

    public PayPalPayment(String email) {
        this.email = email;
    }

    public void processPayment(double amount) {
        this.amount = amount;
        status = "Completed";

        System.out.println("PayPal Payment Successful.");
        logActivity("Paid ₹" + amount + " using PayPal");
    }

    public String getPaymentDetails() {
        return "PayPal Account : " + email +
                "\nAmount : ₹" + amount +
                "\nStatus : " + status;
    }

    public void refundPayment(double amount) {
        status = "Refunded";

        System.out.println("Refunded ₹" + amount + " to PayPal Account.");
        logActivity("Refund Successful");
    }

    public double calculateTax() {
        tax = amount * 0.10;
        return tax;
    }

    public void generateTaxInvoice() {
        System.out.println("PayPal Tax Invoice");
        System.out.println("Tax = ₹" + tax);
    }

    public void logActivity(String action) {
        System.out.println("Log : " + action);
    }
}

// -------------------- UPI Payment --------------------

class UPIPayment implements Payable, Taxable, Loggable {

    private String upiId;
    private String status = "Pending";
    private double amount;
    private double tax;

    public UPIPayment(String upiId) {
        this.upiId = upiId;
    }

    public void processPayment(double amount) {
        this.amount = amount;
        status = "Completed";

        System.out.println("UPI Payment Successful.");
        logActivity("Paid ₹" + amount + " using UPI");
    }

    public String getPaymentDetails() {
        return "UPI ID : " + upiId +
                "\nAmount : ₹" + amount +
                "\nStatus : " + status;
    }

    public void refundPayment(double amount) {
        status = "Refunded";

        System.out.println("Refunded ₹" + amount + " to UPI.");
        logActivity("Refund Successful");
    }

    public double calculateTax() {
        tax = amount * 0.05;
        return tax;
    }

    public void generateTaxInvoice() {
        System.out.println("UPI Tax Invoice");
        System.out.println("Tax = ₹" + tax);
    }

    public void logActivity(String action) {
        System.out.println("Log : " + action);
    }
}

// -------------------- Main Class --------------------

public class Ass_13 {

    public static void main(String[] args) {

        // Credit Card Payment
        CreditCardPayment cc = new CreditCardPayment("1234-5678-9012-3456");

        cc.processPayment(2500);
        System.out.println(cc.getPaymentDetails());
        System.out.println("Tax : ₹" + cc.calculateTax());
        cc.generateTaxInvoice();
        cc.refundPayment(2500);

        System.out.println("--------------------------------");

        // PayPal Payment
        PayPalPayment paypal = new PayPalPayment("user@gmail.com");

        paypal.processPayment(5000);
        System.out.println(paypal.getPaymentDetails());
        System.out.println("Tax : ₹" + paypal.calculateTax());
        paypal.generateTaxInvoice();
        paypal.refundPayment(5000);

        System.out.println("--------------------------------");

        // UPI Payment
        UPIPayment upi = new UPIPayment("shiva@ybl");

        upi.processPayment(1500);
        System.out.println(upi.getPaymentDetails());
        System.out.println("Tax : ₹" + upi.calculateTax());
        upi.generateTaxInvoice();
        upi.refundPayment(1500);
    }
}




