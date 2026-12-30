import java.time.LocalDate;

public class SachGiaoKhoa extends Sach {
    private boolean sachMoi;

    public SachGiaoKhoa(String maSach, String tieuDe, String tacGia, int namXuatBan,
            LocalDate ngayNhap, double donGia, int soLuong, String nhaXuatBan, boolean sachMoi) {
        super(maSach, tieuDe, tacGia, namXuatBan, ngayNhap, donGia, soLuong, nhaXuatBan);
        setSachMoi(sachMoi);
    }

    public boolean isSachMoi() {
        return sachMoi;
    }

    public final void setSachMoi(boolean sachMoi) {
        this.sachMoi = sachMoi;
    }

    public static boolean docTinhTrang(String tinhTrang) {
        if (tinhTrang.equals("1")) {
            return true;
        }
        if (tinhTrang.equals("0")) {
            return false;
        }
        throw new IllegalArgumentException("Tình trạng phải là 1 hoặc 0.");
    }

    @Override
    public void tinhThanhTien() {
        double tien = getSoLuong() * getDonGia();
        if (!sachMoi) {
            tien = tien * 0.5;
        }
        setThanhTien(tien);
    }

    @Override
    public String toString() {
        String tinhTrang = "Cũ";
        if (sachMoi) {
            tinhTrang = "Mới";
        }
        return "Giáo khoa | " + super.toString() + " | Tình trạng: " + tinhTrang;
    }

    @Override
    public String taoDongFile() {
        String tinhTrang = "0";
        if (sachMoi) {
            tinhTrang = "1";
        }
        return "GK;" + super.taoDongFile() + ";" + tinhTrang;
    }
}
