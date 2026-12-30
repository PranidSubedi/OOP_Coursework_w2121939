package uk.ac.westminster.it_support_desk.models;

public class Customer {

    private Long customerId;
    private String customerName;
    private String customerEmail;

    public Customer(String customerEmail, String customerName, Long customerId) {
        this.customerEmail = customerEmail;
        this.customerName = customerName;
        this.customerId = customerId;
    }

    public Customer() {}

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        if (customerId == null || customerId >= 0){
            this.customerId = customerId;}
        else {
            throw new IllegalArgumentException("Negative id is not allowed");
        }
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }
}
