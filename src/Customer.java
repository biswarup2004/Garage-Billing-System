public class Customer {
    private String customerName;
    private String phoneNo;
    private Car car;

    public Customer(String customerName, String phoneNo, Car car) {
        this.customerName = customerName;
        this.phoneNo = phoneNo;
        this.car = car;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public Car getCar() {
        return car;
    }

    public void setCar(Car car) {
        this.car = car;
    }
}
