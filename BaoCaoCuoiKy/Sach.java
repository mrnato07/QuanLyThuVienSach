import java.time.LocalDate;

public abstract class Sach implements ITinhTien {
    private String maSach;
    private String tieuDe;
    private String tacGia;
    private int namXuatBan;
    private LocalDate ngayNhap;
    private double donGia;
    private int soLuong;
    private String nhaXuatBan;
    private double thanhTien;

    public Sach(String maSach, String tieuDe, String tacGia, int namXuatBan,
            LocalDate ngayNhap, double donGia, int soLuong, String nhaXuatBan) {
        setMaSach(maSach);
        setTieuDe(tieuDe);
        setTacGia(tacGia);
        setNamXuatBan(namXuatBan);
        setNgayNhap(ngayNhap);
        setDonGia(donGia);
        setSoLuong(soLuong);
        setNhaXuatBan(nhaXuatBan);
    }

    private String kiemTraChuoi(String giaTri, String tenTruong) {
        if (giaTri == null || giaTri.isBlank()) {
            throw new IllegalArgumentException(tenTruong + " không được để trống.");
        }
        // Mỗi dòng trong file là một sách, các trường cách nhau bằng dấu chấm phẩy.
        if (giaTri.contains(";") || giaTri.contains("\n") || giaTri.contains("\r")) {
            throw new IllegalArgumentException(tenTruong + " chứa ký tự phân cách.");
        }
        return giaTri.trim();
    }

    public String getMaSach() {
        return maSach;
    }

    public final void setMaSach(String maSach) {
        this.maSach = kiemTraChuoi(maSach, "Mã sách");
    }

    public String getTieuDe() {
        return tieuDe;
    }

    public final void setTieuDe(String tieuDe) {
        this.tieuDe = kiemTraChuoi(tieuDe, "Tiêu đề");
    }

    public String getTacGia() {
        return tacGia;
    }

    public final void setTacGia(String tacGia) {
        this.tacGia = kiemTraChuoi(tacGia, "Tác giả");
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public final void setNamXuatBan(int namXuatBan) {
        int namHienTai = LocalDate.now().getYear();
        if (namXuatBan < 1500 || namXuatBan > namHienTai) {
            throw new IllegalArgumentException("Năm xuất bản phải từ 1500 đến " + namHienTai + ".");
        }
        if (ngayNhap != null && namXuatBan > ngayNhap.getYear()) {
            throw new IllegalArgumentException("Năm xuất bản sau năm nhập.");
        }
        this.namXuatBan = namXuatBan;
    }

    public LocalDate getNgayNhap() {
        return ngayNhap;
    }

    public final void setNgayNhap(LocalDate ngayNhap) {
        if (ngayNhap == null || ngayNhap.getYear() < namXuatBan || ngayNhap.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Ngày nhập phải từ năm xuất bản đến hôm nay.");
        }
        this.ngayNhap = ngayNhap;
    }

    public double getDonGia() {
        return donGia;
    }

    public final void setDonGia(double donGia) {
        if (!Double.isFinite(donGia) || donGia <= 0) {
            throw new IllegalArgumentException("Đơn giá phải là số hữu hạn lớn hơn 0.");
        }
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public final void setSoLuong(int soLuong) {
        if (soLuong < 0) {
            throw new IllegalArgumentException("Số lượng không được âm.");
        }
        this.soLuong = soLuong;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public final void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = kiemTraChuoi(nhaXuatBan, "Nhà xuất bản");
    }

    @Override
    public abstract void tinhThanhTien();

    protected void setThanhTien(double thanhTien) {
        if (!Double.isFinite(thanhTien)) {
            throw new IllegalArgumentException("Thành tiền vượt giới hạn.");
        }
        this.thanhTien = thanhTien;
    }

    public double getThanhTien() {
        // Tính lại vì số lượng, đơn giá hoặc thuộc tính riêng có thể đã thay đổi.
        tinhThanhTien();
        return thanhTien;
    }

    @Override
    public String toString() {
        return maSach + " | " + tieuDe + " | Tác giả: " + tacGia + " | Năm XB: " + namXuatBan
                + " | Ngày nhập: " + ngayNhap + " | Đơn giá: " + donGia + " | Số lượng: " + soLuong
                + " | NXB: " + nhaXuatBan + " | Thành tiền: " + getThanhTien();
    }

    public String taoDongFile() {
        return maSach + ";" + tieuDe + ";" + tacGia + ";" + namXuatBan + ";" + ngayNhap
                + ";" + donGia + ";" + soLuong + ";" + nhaXuatBan;
    }
}
