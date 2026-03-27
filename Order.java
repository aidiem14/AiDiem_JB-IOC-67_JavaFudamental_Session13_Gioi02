package Gioi02;

interface Manage<T> {
    void add(T item);
    void update(int index, T item);
    void delete(int index);
    void display();
}

// Lớp đối tượng Đơn hàng
class Order {
    private String orderId;
    private String customerName;

    public Order(String orderId, String customerName) {
        this.orderId = orderId;
        this.customerName = customerName;
    }

    public String getOrderId() { return orderId; }

    @Override
    public String toString() {
        return "Mã đơn hàng: " + orderId + ", Tên khách hàng: " + customerName;
    }
}
