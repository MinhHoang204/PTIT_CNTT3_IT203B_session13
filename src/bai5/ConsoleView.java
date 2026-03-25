package bai5;
import java.util.Scanner;

public class ConsoleView {
    private static Scanner sc = new Scanner(System.in);
    private static BenhNhanController controller = new BenhNhanController();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Xem giường trống");
            System.out.println("2. Tiếp nhận bệnh nhân");
            System.out.println("3. Thoát");
            System.out.print("Chọn: ");

            int choice = getIntInput();

            switch (choice) {
                case 1:
                    xemGiuong();
                    break;
                case 2:
                    tiepNhan();
                    break;
                case 3:
                    System.out.println("Thoát...");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    private static void xemGiuong() {
        // Demo đơn giản
        System.out.println("Hiển thị giường trống (tự implement SQL)");
    }

    private static void tiepNhan() {
        try {
            System.out.print("Tên: ");
            String ten = sc.nextLine();

            System.out.print("Tuổi: ");
            int tuoi = getIntInput();

            System.out.print("Mã giường: ");
            int bedId = getIntInput();

            System.out.print("Tiền: ");
            double tien = getDoubleInput();

            controller.tiepNhanBenhNhan(ten, tuoi, bedId, tien);

        } catch (Exception e) {
            System.out.println(" Dữ liệu không hợp lệ!");
        }
    }

    private static int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.print("Nhập số hợp lệ: ");
            }
        }
    }

    private static double getDoubleInput() {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine());
            } catch (Exception e) {
                System.out.print("Nhập số hợp lệ: ");
            }
        }
    }
}