package com.example.miniproject.controller;

import com.example.miniproject.model.PhongTro;
import java.util.ArrayList;
import java.util.List;

public class PhongTroController {
    private static PhongTroController instance;
    private List<PhongTro> danhSachPhong;

    // Singleton để tránh mất dữ liệu khi chuyển màn hình
    public static PhongTroController getInstance() {
        if (instance == null) {
            instance = new PhongTroController();
        }
        return instance;
    }

    private PhongTroController() {
        danhSachPhong = new ArrayList<>();
        // Dữ liệu mẫu
        danhSachPhong.add(new PhongTro("P001", "Phòng 101", 2500000, false, "", ""));
        danhSachPhong.add(new PhongTro("P002", "Phòng 102", 3000000, true, "Nguyễn Văn A", "0901234567"));
        danhSachPhong.add(new PhongTro("P003", "Phòng 103", 2800000, false, "", ""));
    }

    public List<PhongTro> getDanhSachPhong() {
        return danhSachPhong;
    }

    // CREATE
    public boolean themPhong(PhongTro phong) {
        for (PhongTro p : danhSachPhong) {
            if (p.getMaPhong().equals(phong.getMaPhong())) {
                return false; // Trùng mã
            }
        }
        danhSachPhong.add(phong);
        return true;
    }

    // UPDATE
    public boolean suaPhong(int position, PhongTro phongMoi) {
        if (position < 0 || position >= danhSachPhong.size()) {
            return false;
        }
        danhSachPhong.set(position, phongMoi);
        return true;
    }

    // DELETE
    public void xoaPhong(int position) {
        if (position >= 0 && position < danhSachPhong.size()) {
            danhSachPhong.remove(position);
        }
    }

    // VALIDATE
    public String validate(String maPhong, String tenPhong, String giaThue, String soDienThoai) {
        if (maPhong.isEmpty()) return "Mã phòng không được để trống!";
        if (tenPhong.isEmpty()) return "Tên phòng không được để trống!";
        if (giaThue.isEmpty()) return "Giá thuê không được để trống!";
        if (soDienThoai.isEmpty()) return "Số điện thoại không được để trống!";

        try {
            double gia = Double.parseDouble(giaThue);
            if (gia <= 0) return "Giá thuê phải lớn hơn 0!";
        } catch (NumberFormatException e) {
            return "Giá thuê không hợp lệ!";
        }

        // SĐT VN cơ bản: bắt đầu bằng 0 và có tổng 10 chữ số
        if (!soDienThoai.matches("^0\\d{9}$")) {
            return "Số điện thoại phải gồm 10 chữ số và bắt đầu bằng 0!";
        }
        return null; // null = hợp lệ
    }
}
