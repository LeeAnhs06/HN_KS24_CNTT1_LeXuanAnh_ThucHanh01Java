import java.util.Scanner;

public class Bai01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] studentIds = new String[100];
        int count = 0;
        int choice;

        studentIds[0] = "B2101234";
        studentIds[1] = "B2105678";
        count = 2;

        do {
            System.out.println("\nQUAN LY MA SO SINH VIEN ");
            System.out.println("1. Hien thi danh sach MSSV");
            System.out.println("2. Them moi MSSV");
            System.out.println("3. Cap nhat MSSV");
            System.out.println("4. Xoa MSSV");
            System.out.println("5. Tim kiem MSSV");
            System.out.println("6. Thoat");
            System.out.print("Nhap lua chon cua ban: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                // Chuc nang hien thi
                if (count == 0) {
                    System.out.println("Danh sach rong");
                } else {
                    System.out.println("\nDANH SACH MSSV");
                    for (int i = 0; i < count; i++) {
                        System.out.println("STT " + (i + 1) + ": " + studentIds[i]);
                    }
                }
            } else if (choice == 2) {
                // Chuc nang them moi
                if (count >= 100) {
                    System.out.println("Mang da day, khong the them!");
                } else {
                    String newId;
                    boolean valid = false;
                    do {
                        System.out.print("Nhap MSSV moi (B + 7 chu so): ");
                        newId = scanner.nextLine();
                        if (newId.matches("B[0-9]{7}")) {
                            valid = true;
                            studentIds[count] = newId;
                            count++;
                            System.out.println("Da them thanh cong");
                        } else {
                            System.out.println("MSV khong hop le");
                        }
                    } while (!valid);
                }
            } else if (choice == 3) {
                //Chuc nang cap nhat
                System.out.print("Nhap vi tri can sua:");
                int index = scanner.nextInt();
                scanner.nextLine();
                if (index < 0 || index >= count) {
                    System.out.println("Vi tri khong hop le");
                } else {
                    String newId;
                    boolean valid = false;
                    do {
                        System.out.print("Nhap MSSV moi (B + 7 chu so): ");
                        newId = scanner.nextLine();

                        if (newId.matches("B[0-9]{7}")) {
                            valid = true;
                            studentIds[index] = newId;
                            System.out.println("Cap nhat thanh cong");
                        } else {
                            System.out.println("MSV khong hop le");
                        }
                    } while (!valid);
                }
            } else if (choice ==4 ) {
                //Chuc nang xoa
                    System.out.println("Chua lam");
            } else if (choice == 5) {
                // Chuc nag tim kiem
                    System.out.println("Chua lam");
            } else if (choice == 6) {
                System.out.println("Done");
            } else {
                System.out.println("Nhap lai lua chon");
            }
        } while (choice != 6);
        scanner.close();
    }
}


