import java.time.LocalDate;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao(String maSach, String tieuDe, String tacGia, int namXuatBan,
            LocalDate ngayNhap, double donGia, int soLuong, String nhaXuatBan, double thue) {
        super(maSach, tieuDe, tacGia, namXuatBan, ngayNhap, donGia, soLuong, nhaXuatBan);
        setThue(thue);
    }

    public double getThue() {
        return thue;
    }

    public final void setThue(double thue) {
        if (!Double.isFinite(thue) || thue < 0) {
            throw new IllegalArgumentException("Thuế phải là số hữu hạn không âm.");
        }
        this.thue = thue;
    }

    @Override
    public void tinhThanhTien() {
        setThanhTien(getSoLuong() * getDonGia() + thue);
    }

    @Override
    public String toString() {
        return "Tham khảo | " + super.toString() + " | Thuế: " + thue;
    }

    @Override
    public String taoDongFile() {
        return "TK;" + super.taoDongFile() + ";" + thue;
    }
}
