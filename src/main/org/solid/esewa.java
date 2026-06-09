package org.solid;

public class esewa implements paymentGateway {

    @Override
    public void connection() {
        System.out.println("Connecting to eSewa payment gateway...");
    }

}
