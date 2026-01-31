import entity.Book;
import service.BookService;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static BookService bookService = new BookService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("CHUONG TRINH QUAN LY SACH\n");
        
        int luaChon;
        do {
            hienThiMenu();
            luaChon = nhapSoNguyen("Nhap lua chon: ");
            xuLyLuaChon(luaChon);
        } while (luaChon != 0);
        
        System.out.println("Ket thuc chuong trinh!");
        scanner.close();
    }

    private static void hienThiMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Them sach");
        System.out.println("2. Xoa sach theo ma");
        System.out.println("3. Cap nhat sach theo ma");
        System.out.println("4. Xuat tat ca sach");
        System.out.println("5. Tim sach chua 'Lap trinh'");
        System.out.println("6. Lay K sach co gia <= P");
        System.out.println("7. Tim sach theo danh sach tac gia");
        System.out.println("0. Thoat");
    }

    private static void xuLyLuaChon(int luaChon) {
        System.out.println();
        switch (luaChon) {
            case 1: themSach(); break;
            case 2: xoaSach(); break;
            case 3: capNhatSach(); break;
            case 4: xuatTatCaSach(); break;
            case 5: timSachLapTrinh(); break;
            case 6: timSachTheoGia(); break;
            case 7: timSachTheoTacGia(); break;
            case 0: break;
            default: System.out.println("Lua chon khong hop le!");
        }
    }

    private static void themSach() {
        System.out.println("--- THEM SACH ---");
        
        int maSach = nhapSoNguyen("Nhap ma sach: ");
        
        if (bookService.timSachTheoMa(maSach) != null) {
            System.out.println("Loi: Ma sach " + maSach + " da ton tai!");
            return;
        }
        
        String tenSach = nhapChuoi("Nhap ten sach: ");
        if (tenSach.trim().isEmpty()) {
            System.out.println("Loi: Ten sach khong duoc trong!");
            return;
        }
        
        String tacGia = nhapChuoi("Nhap tac gia: ");
        if (tacGia.trim().isEmpty()) {
            System.out.println("Loi: Tac gia khong duoc trong!");
            return;
        }
        
        double donGia = nhapSoThuc("Nhap don gia: ");
        if (donGia <= 0) {
            System.out.println("Loi: Don gia phai > 0!");
            return;
        }
        
        Book book = new Book(maSach, tenSach, tacGia, donGia);
        if (bookService.themSach(book)) {
            System.out.println("Da them sach thanh cong!");
        } else {
            System.out.println("Them sach that bai!");
        }
    }

    private static void xoaSach() {
        System.out.println("--- XOA SACH ---");
        
        int maSach = nhapSoNguyen("Nhap ma sach can xoa: ");
        
        Book book = bookService.timSachTheoMa(maSach);
        if (book == null) {
            System.out.println("Khong tim thay sach co ma " + maSach);
            return;
        }
        
        System.out.println("Thong tin sach se xoa:");
        System.out.println(book);
        
        String xacNhan = nhapChuoi("Xac nhan xoa? (Y/N): ");
        if (xacNhan.equalsIgnoreCase("Y")) {
            if (bookService.xoaSach(maSach)) {
                System.out.println("Da xoa sach!");
            } else {
                System.out.println("Xoa that bai!");
            }
        } else {
            System.out.println("Da huy!");
        }
    }

    private static void capNhatSach() {
        System.out.println("--- CAP NHAT SACH ---");
        
        int maSach = nhapSoNguyen("Nhap ma sach can cap nhat: ");
        
        Book book = bookService.timSachTheoMa(maSach);
        if (book == null) {
            System.out.println("Khong tim thay sach co ma " + maSach);
            return;
        }
        
        System.out.println("Thong tin hien tai:");
        System.out.println(book);
        System.out.println("\nNhap thong tin moi (Enter = giu nguyen):");
        
        String tenSachMoi = nhapChuoi("Ten sach [" + book.getTenSach() + "]: ");
        if (tenSachMoi.trim().isEmpty()) {
            tenSachMoi = book.getTenSach();
        }
        
        String tacGiaMoi = nhapChuoi("Tac gia [" + book.getTacGia() + "]: ");
        if (tacGiaMoi.trim().isEmpty()) {
            tacGiaMoi = book.getTacGia();
        }
        
        String donGiaStr = nhapChuoi("Don gia [" + book.getDonGia() + "]: ");
        double donGiaMoi;
        if (donGiaStr.trim().isEmpty()) {
            donGiaMoi = book.getDonGia();
        } else {
            try {
                donGiaMoi = Double.parseDouble(donGiaStr);
                if (donGiaMoi <= 0) {
                    System.out.println("Don gia khong hop le! Giu gia cu.");
                    donGiaMoi = book.getDonGia();
                }
            } catch (NumberFormatException e) {
                System.out.println("Don gia khong hop le! Giu gia cu.");
                donGiaMoi = book.getDonGia();
            }
        }
        
        if (bookService.capNhatSach(maSach, tenSachMoi, tacGiaMoi, donGiaMoi)) {
            System.out.println("Da cap nhat sach!");
        } else {
            System.out.println("Cap nhat that bai!");
        }
    }

    private static void xuatTatCaSach() {
        System.out.println("--- DANH SACH SACH ---");
        
        if (bookService.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }
        
        System.out.println("Tong so: " + bookService.getSoLuongSach() + " cuon\n");
        inDanhSachSach(bookService.layTatCaSach());
    }

    private static void timSachLapTrinh() {
        System.out.println("--- TIM SACH 'LAP TRINH' ---");
        
        List<Book> ketQua = bookService.timSachTheoTieuDe("Lap trinh");
        
        if (ketQua.isEmpty()) {
            System.out.println("Khong tim thay!");
        } else {
            System.out.println("Tim thay " + ketQua.size() + " cuon:\n");
            inDanhSachSach(ketQua);
        }
    }

    private static void timSachTheoGia() {
        System.out.println("--- TIM SACH THEO GIA ---");
        
        int k = nhapSoNguyen("Nhap so luong toi da K: ");
        if (k <= 0) {
            System.out.println("K phai > 0!");
            return;
        }
        
        double p = nhapSoThuc("Nhap gia tran P: ");
        if (p < 0) {
            System.out.println("P phai >= 0!");
            return;
        }
        
        List<Book> ketQua = bookService.laySachTheoGia(k, p);
        
        if (ketQua.isEmpty()) {
            System.out.println("Khong tim thay sach nao!");
        } else {
            System.out.println("Tim thay " + ketQua.size() + " cuon (max=" + k + ", gia<=" + p + "):\n");
            inDanhSachSach(ketQua);
        }
    }

    private static void timSachTheoTacGia() {
        System.out.println("--- TIM SACH THEO TAC GIA ---");
        
        int soLuong = nhapSoNguyen("Nhap so luong tac gia: ");
        if (soLuong <= 0) {
            System.out.println("So luong phai > 0!");
            return;
        }
        
        List<String> danhSachTacGia = new ArrayList<>();
        for (int i = 0; i < soLuong; i++) {
            String tacGia = nhapChuoi("Tac gia " + (i + 1) + ": ");
            if (!tacGia.trim().isEmpty()) {
                danhSachTacGia.add(tacGia.trim());
            }
        }
        
        if (danhSachTacGia.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }
        
        List<Book> ketQua = bookService.laySachTheoTacGia(danhSachTacGia);
        
        if (ketQua.isEmpty()) {
            System.out.println("Khong tim thay sach nao!");
        } else {
            System.out.println("Tim thay " + ketQua.size() + " cuon:\n");
            inDanhSachSach(ketQua);
        }
    }

    private static void inDanhSachSach(List<Book> danhSach) {
        System.out.println("Ma Sach    Ten Sach                       Tac Gia              Don Gia");
        System.out.println("------------------------------------------------------------------------");
        for (Book book : danhSach) {
            System.out.println(book);
        }
        System.out.println();
    }

    private static int nhapSoNguyen(String thongBao) {
        while (true) {
            try {
                System.out.print(thongBao);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen!");
            }
        }
    }

    private static double nhapSoThuc(String thongBao) {
        while (true) {
            try {
                System.out.print(thongBao);
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so hop le!");
            }
        }
    }

    private static String nhapChuoi(String thongBao) {
        System.out.print(thongBao);
        return scanner.nextLine();
    }
}
