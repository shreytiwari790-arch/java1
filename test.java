package test.java;
abstract class Ride {
    double fare;
    String time;
    Ride(double fare, String time) {
        this.fare = fare;
        this.time = time;
    }
    abstract void book();
    abstract void cancel();
    abstract void refund();
}
class Customer extends Ride {
    private boolean isBooked = false;
    private boolean isCancelled = false;
    private double refundAmount = 0;

    Customer(double fare, String time) {
        super(fare, time);
    }
    @Override
    void book() {
        isBooked = true;
        System.out.println("Ride booked for ₹" + fare + " at " + time);
    }
    @Override
    void cancel() {
        if (isBooked && !isCancelled) {
            isCancelled = true;
            refundAmount = 300;  // refund logic
            System.out.println("Ride cancelled. Eligible refund: ₹" + refundAmount);
        } else {
            System.out.println("No active booking to cancel.");
        }
    }
    @Override
    void refund() {
        if (isCancelled) {
            System.out.println("Refund of ₹" + refundAmount + " processed successfully.");
        } else {
            System.out.println("No refund available.");
        }
    }
}

// Main class
public class test1 {
    public static void main(String[] args) {
        Ride r = new Customer(500, "10:00 AM");
        r.book();
        r.cancel();
        r.refund();
    }
}
