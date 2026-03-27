package Gioi02;

import java.util.Scanner;

public class MainApp {
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        OrderManager manager = new OrderManager();
        int choice;

        do {
            System.out.println("\n**************** MENU QUẢN LÝ ĐƠN HÀNG ****************");
            System.out.println("1. Thêm đơn hàng");
            System.out.println("2. Sửa đơn hàng");
            System.out.println("3. Xóa đơn hàng");
            System.out.println("4. Hiển thị danh sách đơn hàng");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                choice = -1;
            }

            switch (choice) {
                case 1:
                    String id = inputWithValidation("Nhập mã đơn hàng:");
                    String name = inputWithValidation("Nhập tên khách hàng:");
                    manager.add(new Order(id, name));
                    System.out.println("Đơn hàng đã được thêm thành công.");
                    break;

                case 2:
                    manager.display();
                    String editId = inputWithValidation("Nhập mã đơn hàng cần sửa:");
                    int editIndex = manager.findIndexById(editId);
                    if (editIndex != -1) {
                        String newName = inputWithValidation("Nhập tên khách hàng mới:");
                        manager.update(editIndex, new Order(editId, newName));
                        System.out.println("Đơn hàng đã được sửa thành công.");
                    } else {
                        System.out.println("Không tìm thấy mã đơn hàng này!");
                    }
                    break;

                case 3:
                    manager.display();
                    String delId = inputWithValidation("Nhập mã đơn hàng cần xóa:");
                    int delIndex = manager.findIndexById(delId);
                    if (delIndex != -1) {
                        manager.delete(delIndex);
                        System.out.println("Đơn hàng đã được xóa thành công.");
                    } else {
                        System.out.println("Không tìm thấy đơn hàng nào có id = " + delId);
                    }
                    break;

                case 4:
                    manager.display();
                    break;
            }
        } while (choice != 5);
        System.out.println("Chào tạm biệt!");
    }

    // Hàm kiểm tra nhập liệu không được để trống
    private static String inputWithValidation(String prompt) {
        while (true) {
            System.out.println(prompt);
            String input = sc.nextLine().trim();
            if (!input.isEmpty()) return input;
            System.out.println("Vui lòng ko để trống !");
        }
    }
}
