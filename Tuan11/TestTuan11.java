import java.util.Scanner;

public class TestTuan11 {
    public static void main(String[] args) {
        Scanner mayDoc = new Scanner(System.in);
        ThuVien thuVien = new ThuVien(mayDoc);

        for (int lanNhap = 1; lanNhap <= 3; lanNhap++) {
            boolean daThem;
            do {
                daThem = nhapVaThemSach(mayDoc, thuVien, lanNhap);
            } while (!daThem);
        }

        System.out.println("\n===== DANH SÁCH SÁCH =====");
        thuVien.hienThiDanhSach();
        System.out.println("Tổng tiền tất cả sách: " + thuVien.tinhTongTien());
        mayDoc.close();
    }

    private static boolean nhapVaThemSach(Scanner mayDoc, ThuVien thuVien, int lanNhap) {
        if (lanNhap == 1) {
            System.out.println("\n1. Nhập sách giáo khoa để tạo đối tượng trước khi thêm");
        } else if (lanNhap == 2) {
            System.out.println("\n2. Nhập sách tham khảo");
        } else {
            System.out.println("\n3. Nhập sách giáo khoa");
        }

        String maSach = docDong(mayDoc, "Mã sách: ").trim();
        int ngay = docSoNguyen(mayDoc, "Ngày nhập: ");
        int thang = docSoNguyen(mayDoc, "Tháng nhập: ");
        int nam = docSoNguyen(mayDoc, "Năm nhập: ");
        double donGia = docSoThuc(mayDoc, "Đơn giá: ");
        int soLuong = docSoNguyen(mayDoc, "Số lượng: ");
        String nhaXuatBan = docDong(mayDoc, "Nhà xuất bản: ");

        if (lanNhap == 2) {
            double thue = docSoThuc(mayDoc, "Thuế: ");
            return thuVien.themSach(maSach, ngay, thang, nam, donGia, soLuong, nhaXuatBan, thue);
        }

        String tinhTrangMoiCu = docTinhTrang(mayDoc);
        if (lanNhap == 1) {
            boolean sachMoi = tinhTrangMoiCu.equals("1");
            Sach sach = new SachGiaoKhoa(maSach, ngay, thang, nam, donGia, soLuong, nhaXuatBan, sachMoi);
            return thuVien.themSach(sach);
        }
        return thuVien.themSach(maSach, ngay, thang, nam, donGia, soLuong, nhaXuatBan, tinhTrangMoiCu);
    }

    private static String docDong(Scanner mayDoc, String thongBao) {
        System.out.print(thongBao);
        return mayDoc.nextLine();
    }

    private static int docSoNguyen(Scanner mayDoc, String thongBao) {
        while (true) {
            try {
                return Integer.parseInt(docDong(mayDoc, thongBao).trim());
            } catch (NumberFormatException loi) {
                System.out.println("Vui lòng nhập số nguyên.");
            }
        }
    }

    private static double docSoThuc(Scanner mayDoc, String thongBao) {
        while (true) {
            try {
                return Double.parseDouble(docDong(mayDoc, thongBao).trim());
            } catch (NumberFormatException loi) {
                System.out.println("Vui lòng nhập số.");
            }
        }
    }

    private static String docTinhTrang(Scanner mayDoc) {
        while (true) {
            String tinhTrang = docDong(mayDoc, "Tình trạng (1 = mới, 0 = cũ): ").trim();
            if (tinhTrang.equals("1") || tinhTrang.equals("0")) {
                return tinhTrang;
            }
            System.out.println("Vui lòng nhập 1 hoặc 0.");
        }
    }
}
