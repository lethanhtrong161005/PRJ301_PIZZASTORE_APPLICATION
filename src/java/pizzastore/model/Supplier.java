package pizzastore.model;

public class Supplier {

    private int supplierId;
    private String companyName;
    private String address;
    private String phone;
    private boolean status;

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public Supplier() {
    }

    public Supplier(int supplierId, String companyName, String address, String phone, boolean status) {
        this.supplierId = supplierId;
        this.companyName = companyName;
        this.address = address;
        this.phone = phone;
        this.status = status;
    }

    

    public int getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(int supplierId) {
        this.supplierId = supplierId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
