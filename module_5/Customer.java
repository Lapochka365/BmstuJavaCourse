public class Customer {
    private int id;
    private String fullName;

    Customer(int id, String fullName) {
        this.id = id;
        this.fullName = fullName;
    }

    int getId() {
        return this.id;
    }

    String getFullName() {
        return this.fullName;
    }
}
