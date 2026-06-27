import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Khai báo các biến lưu trữ toàn cục (bên ngoài vòng lặp)
        int countEmployee = 0;
        double totalSalary = 0;
        double maxSalary = 0;
        double minSalary = 0;
        double totalBonus = 0; // Biến tính tổng tiền thưởng cho Chức năng 3

        do {
            // Đã sửa lại Menu cho đúng với bài toán Quản lý lương
            System.out.println("\n******** MENU QUẢN LÝ LƯƠNG ********");
            System.out.println("1.\t Nhập lương nhân viên");
            System.out.println("2.\t Hiển thị thống kê");
            System.out.println("3.\t Tính tổng số tiền thưởng");
            System.out.println("4.\t Thoát");

            System.out.print("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    do {
                        System.out.print("Nhập lương nhân viên (Triệu VNĐ, 0-500), nhập -1 để dừng: ");
                        double salary = Double.parseDouble(sc.nextLine());

                        if (salary == -1) {
                            break;
                        } else if (salary < 0 || salary > 500) {
                            System.out.println("=> Lương không hợp lệ, vui lòng nhập lại!");
                        } else {
                            countEmployee++;
                            totalSalary += salary;

                            if (countEmployee == 1) {
                                maxSalary = salary;
                                minSalary = salary;
                            } else {
                                maxSalary = Math.max(salary, maxSalary);
                                minSalary = Math.min(salary, minSalary);
                            }

                            System.out.print("=> Phân loại: ");
                            if (salary < 5) {
                                System.out.println("Thu nhập thấp");
                            } else if (salary < 15) {
                                System.out.println("Thu nhập trung bình");
                            } else if (salary < 50) {
                                System.out.println("Thu nhập khá");
                            } else {
                                System.out.println("Thu nhập cao");
                            }

                            if (salary < 5) {
                                totalBonus += salary * 0.05;
                            } else if (salary < 15) {
                                totalBonus += salary * 0.10;
                            } else if (salary < 50) {
                                totalBonus += salary * 0.15;
                            } else if (salary < 100) {
                                totalBonus += salary * 0.20;
                            } else {
                                totalBonus += salary * 0.25;
                            }
                        }
                    } while (true);
                    break;

                case 2:
                    System.out.println("\n--- BẢNG THỐNG KÊ ---");
                    if (countEmployee == 0) {
                        System.out.println("Chưa có dữ liệu");
                    } else {
                        double avgSalary = totalSalary / countEmployee;
                        System.out.println("Số nhân viên đã nhập: " + countEmployee);
                        System.out.printf("Lương trung bình: %.2f Triệu VNĐ\n", avgSalary);
                        System.out.println("Lương cao nhất: " + maxSalary + " Triệu VNĐ");
                        System.out.println("Lương thấp nhất: " + minSalary + " Triệu VNĐ");
                        System.out.println("Tổng tiền lương: " + totalSalary + " Triệu VNĐ");
                    }
                    break;

                case 3:
                    System.out.println("\n--- TỔNG TIỀN THƯỞNG ---");
                    if (countEmployee == 0) {
                        System.out.println("Chưa có dữ liệu để tính thưởng");
                    } else {
                        System.out.printf("Tổng số tiền thưởng cho toàn bộ nhân viên: %.2f Triệu VNĐ\n", totalBonus);
                    }
                    break;

                case 4:
                    System.out.println("Đã thoát chương trình quản lý.");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng chọn từ 1 đến 4.");
            }
        } while (true);
    }
}