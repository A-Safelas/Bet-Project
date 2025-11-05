package com.eap.plh24;
public class GoldCustomer extends Customer {
    public GoldCustomer(String name) {
        super(name);
    }
    public int getMaxStake() {

        return 1000;
    }
}
