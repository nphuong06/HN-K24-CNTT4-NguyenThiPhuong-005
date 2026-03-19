package ra.presentation;

import ra.business.DocumentBusiness;
import ra.entity.Document;
import java.util.Scanner;

public class DocumentManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DocumentBusiness business = DocumentBusiness.getInstance();

        while (true) {
            System.out.println("\n**************** QUẢN LÝ TÀI LIỆU SỐ ****************");
            System.out.println("1. Hiển thị danh sách");
            System.out.println("2. Thêm mới tài liệu");
            System.out.println("3. Cập nhật thông tin (theo ID)");
            System.out.println("4. Xóa tài liệu");
            System.out.println("5. Tìm kiếm theo tên");
            System.out.println("6. Lọc tài liệu phổ biến (Lượt tải >= 1000)");
            System.out.println("7. Sắp xếp lượt tải giảm dần");
            System.out.println("8. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            
            try {
                int choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1: business.displayAll(); break;
                    case 2:
                        Document newDoc = new Document();
                        newDoc.inputData(sc);
                        business.addDocument(newDoc);
                        break;
                    case 4:
                        System.out.print("Nhập ID cần xóa: ");
                        business.deleteDocument(sc.nextLine());
                        break;
                    case 8:
                        System.exit(0);
                    default:
                        System.out.println("Chọn từ 1-8!");
                }
            } catch (Exception e) {
                System.err.println("Lỗi nhập liệu, vui lòng thử lại!");
            }
        }
    }
}