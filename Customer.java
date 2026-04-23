public class Customer {
    private String customerId;
    private String name;
    private String email;
    private String password;

    public Customer(String customerId, String name, String email, String password) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }

    @Override
    public String toString() {
        return "Customer[id=" + customerId + ", name=" + name + ", email=" + email + "]";
    }
}
