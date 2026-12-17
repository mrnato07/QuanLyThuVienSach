import java.util.Scanner;

public class ThuVien {
    private final DSSach danhSach;

    public ThuVien(Scanner mayDoc) {
        danhSach = new DSSach(mayDoc);
    }

    public boolean themSach(Sach sach) {
        return danhSach.themSach(sach);
    }

    public boolean themSach(String maSach, int ngay, int thang, int nam,
            double donGia, int soLuong, String nhaXuatBan, double thue) {
        Sach sach = new SachThamKhao(maSach, ngay, thang, nam, donGia, soLuong, nhaXuatBan, thue);
        return themSach(sach);
    }

    public boolean themSach(String maSach, int ngay, int thang, int nam,
            double donGia, int soLuong, String nhaXuatBan, String tinhTrangMoiCu) {
        boolean sachMoi = tinhTrangMoiCu.trim().equals("1");
        Sach sach = new SachGiaoKhoa(maSach, ngay, thang, nam, donGia, soLuong, nhaXuatBan, sachMoi);
        return themSach(sach);
    }

    public void hienThiDanhSach() {
        danhSach.hienThiDanhSach();
    }

    public double tinhTongTien() {
        double tongTien = 0;
        for (Sach sach : danhSach.getDanhSach()) {
            // getThanhTien() gọi bản tinhThanhTien() của loại sách thực tế.
            tongTien += sach.getThanhTien();
        }
        return tongTien;
    }
}
