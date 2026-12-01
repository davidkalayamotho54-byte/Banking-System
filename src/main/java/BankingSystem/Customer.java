
package BankingSystem;

public class Customer {

    private long customerId;
    private String firstName;
    private String address;
    private String phoneNumber;
    private String email;

    private boolean employed;
    private String companyName;
    private String companyAddress;

    // Constructor with all customer details
    public Customer(long customerId, String firstName,
                    String address, String phoneNumber,
                    String email, boolean employed,
                    String companyName, String companyAddress) {

        this.customerId = customerId;
        this.firstName = firstName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.employed = employed;
        this.companyName = companyName;
        this.companyAddress = companyAddress;
    }

    // Getters
    public long getCustomerId() {
        return customerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getAddress() {
        return address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public boolean isEmployed() {
        return employed;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getCompanyAddress() {
        return companyAddress;
    }

    // Setters
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setEmployed(boolean employed) {
        this.employed = employed;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public void setCompanyAddress(String companyAddress) {
        this.companyAddress = companyAddress;
    }
}
