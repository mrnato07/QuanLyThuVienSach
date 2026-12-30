import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

public class DSSach {
    private ArrayList<Sach> danhSach = new ArrayList<>();

    private int timViTri(String maSach) {
        for (int i = 0; i < danhSach.size(); i++) {
            if (danhSach.get(i).getMaSach().equalsIgnoreCase(maSach)) {
                return i;
            }
        }
        return -1;
    }

    private int timViTriBatBuoc(String maSach) throws KhongTimThaySachException {
        int viTri = timViTri(maSach);
        if (viTri == -1) {
            throw new KhongTimThaySachException(maSach);
        }
        return viTri;
    }

    public Sach timSach(String maSach) throws KhongTimThaySachException {
        return danhSach.get(timViTriBatBuoc(maSach));
    }

    public void themSach(Sach sach) {
        if (timViTri(sach.getMaSach()) != -1) {
            throw new IllegalArgumentException("Trùng mã sách " + sach.getMaSach());
        }
        sach.tinhThanhTien();
        danhSach.add(sach);
    }

    public void themSach(String maSach, String tieuDe, String tacGia, int namXuatBan,
            LocalDate ngayNhap, double donGia, int soLuong, String nhaXuatBan, boolean sachMoi) {
        Sach sach = new SachGiaoKhoa(maSach, tieuDe, tacGia, namXuatBan,
                ngayNhap, donGia, soLuong, nhaXuatBan, sachMoi);
        themSach(sach);
    }

    public void themSach(String maSach, String tieuDe, String tacGia, int namXuatBan,
            LocalDate ngayNhap, double donGia, int soLuong, String nhaXuatBan, double thue) {
        Sach sach = new SachThamKhao(maSach, tieuDe, tacGia, namXuatBan,
                ngayNhap, donGia, soLuong, nhaXuatBan, thue);
        themSach(sach);
    }

    public void suaSach(Sach sachMoi) throws KhongTimThaySachException {
        int viTri = timViTriBatBuoc(sachMoi.getMaSach());
        sachMoi.tinhThanhTien();
        danhSach.set(viTri, sachMoi);
    }

    public void xoaSach(String maSach) throws KhongTimThaySachException {
        int viTri = timViTriBatBuoc(maSach);
        danhSach.remove(viTri);
    }

    public void hienThiDanhSach() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sách trống.");
        }
        for (Sach sach : danhSach) {
            System.out.println(sach);
        }
    }

    public void thongKe() {
        double tienGiaoKhoa = 0;
        double tienThamKhao = 0;
        double tongDonGia = 0;
        int demThamKhao = 0;
        for (Sach sach : danhSach) {
            if (sach instanceof SachGiaoKhoa) {
                tienGiaoKhoa += sach.getThanhTien();
            } else if (sach instanceof SachThamKhao) {
                tienThamKhao += sach.getThanhTien();
                tongDonGia += sach.getDonGia();
                demThamKhao++;
            }
        }
        double tongTien = tienGiaoKhoa + tienThamKhao;
        if (!Double.isFinite(tongTien) || !Double.isFinite(tongDonGia)) {
            throw new IllegalArgumentException("Giá trị thống kê vượt giới hạn.");
        }
        System.out.println("Tổng tiền sách giáo khoa: " + tienGiaoKhoa);
        System.out.println("Tổng tiền sách tham khảo: " + tienThamKhao);
        System.out.println("Tổng tiền tất cả sách: " + tongTien);
        if (demThamKhao > 0) {
            System.out.println("Trung bình đơn giá sách tham khảo: " + tongDonGia / demThamKhao);
        } else {
            System.out.println("Chưa có sách tham khảo để tính trung bình.");
        }
    }

    public void xuatGiaoKhoaTheoNhaXuatBan(String nhaXuatBan) {
        boolean coKetQua = false;
        for (Sach sach : danhSach) {
            if (sach instanceof SachGiaoKhoa && sach.getNhaXuatBan().equalsIgnoreCase(nhaXuatBan)) {
                System.out.println(sach);
                coKetQua = true;
            }
        }
        if (!coKetQua) {
            System.out.println("Không có sách giáo khoa của nhà xuất bản " + nhaXuatBan);
        }
    }

    public void ghiFile() throws IOException {
        try (BufferedWriter boGhi = new BufferedWriter(new FileWriter("SACH.TXT", StandardCharsets.UTF_8))) {
            for (Sach sach : danhSach) {
                boGhi.write(sach.taoDongFile());
                boGhi.newLine();
            }
        }
    }

    private void themTuDongFile(String dong) {
        // Giữ cả trường rỗng ở cuối để phát hiện sách thiếu thuế hoặc tình trạng.
        String[] cot = dong.split(";", -1);
        if (cot.length != 10) {
            throw new IllegalArgumentException("Mỗi dòng phải có 10 trường.");
        }
        String loai = cot[0];
        String maSach = cot[1];
        String tieuDe = cot[2];
        String tacGia = cot[3];
        int namXuatBan = Integer.parseInt(cot[4]);
        LocalDate ngayNhap = LocalDate.parse(cot[5]);
        double donGia = Double.parseDouble(cot[6]);
        int soLuong = Integer.parseInt(cot[7]);
        String nhaXuatBan = cot[8];

        if (loai.equals("GK")) {
            boolean sachMoi = SachGiaoKhoa.docTinhTrang(cot[9]);
            themSach(maSach, tieuDe, tacGia, namXuatBan, ngayNhap, donGia, soLuong, nhaXuatBan, sachMoi);
        } else if (loai.equals("TK")) {
            double thue = Double.parseDouble(cot[9]);
            themSach(maSach, tieuDe, tacGia, namXuatBan, ngayNhap, donGia, soLuong, nhaXuatBan, thue);
        } else {
            throw new IllegalArgumentException("Loại sách phải là GK hoặc TK.");
        }
    }

    public void docFile() throws IOException {
        DSSach tam = new DSSach();
        int soDong = 0;
        try (BufferedReader boDoc = new BufferedReader(new FileReader("SACH.TXT", StandardCharsets.UTF_8))) {
            String dong = boDoc.readLine();
            while (dong != null) {
                soDong++;
                tam.themTuDongFile(dong);
                dong = boDoc.readLine();
            }
        } catch (DateTimeParseException loi) {
            throw new IOException("Dòng " + soDong + " có ngày nhập không hợp lệ.", loi);
        } catch (IllegalArgumentException loi) {
            throw new IOException("Dòng " + soDong + ": " + loi.getMessage(), loi);
        }
        // Chỉ thay danh sách cũ khi đã kiểm tra thành công mọi dòng.
        danhSach = tam.danhSach;
    }
}
