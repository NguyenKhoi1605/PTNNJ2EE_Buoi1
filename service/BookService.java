package service;

import entity.Book;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class BookService {
    private ArrayList<Book> danhSachSach;

    public BookService() {
        this.danhSachSach = new ArrayList<>();
    }

    public boolean themSach(Book book) {
        if (timSachTheoMa(book.getMaSach()) != null) {
            return false;
        }
        return danhSachSach.add(book);
    }

    public boolean xoaSach(int maSach) {
        Book book = timSachTheoMa(maSach);
        if (book != null) {
            return danhSachSach.remove(book);
        }
        return false;
    }

    public boolean capNhatSach(int maSach, String tenSachMoi, String tacGiaMoi, double donGiaMoi) {
        Book book = timSachTheoMa(maSach);
        if (book != null) {
            book.setTenSach(tenSachMoi);
            book.setTacGia(tacGiaMoi);
            book.setDonGia(donGiaMoi);
            return true;
        }
        return false;
    }

    public Book timSachTheoMa(int maSach) {
        for (Book book : danhSachSach) {
            if (book.getMaSach() == maSach) {
                return book;
            }
        }
        return null;
    }

    public ArrayList<Book> layTatCaSach() {
        return danhSachSach;
    }

    public List<Book> timSachTheoTieuDe(String tuKhoa) {
        return danhSachSach.stream()
                .filter(book -> book.getTenSach().toLowerCase().contains(tuKhoa.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Book> laySachTheoGia(int k, double giaTran) {
        return danhSachSach.stream()
                .filter(book -> book.getDonGia() <= giaTran)
                .limit(k)
                .collect(Collectors.toList());
    }

    public List<Book> laySachTheoTacGia(List<String> danhSachTacGia) {
        return danhSachSach.stream()
                .filter(book -> {
                    for (String tacGia : danhSachTacGia) {
                        if (book.getTacGia().equalsIgnoreCase(tacGia.trim())) {
                            return true;
                        }
                    }
                    return false;
                })
                .collect(Collectors.toList());
    }

    public boolean isEmpty() {
        return danhSachSach.isEmpty();
    }

    public int getSoLuongSach() {
        return danhSachSach.size();
    }
}
