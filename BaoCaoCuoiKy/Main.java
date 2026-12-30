import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    private static Scanner banPhim = new Scanner(System.in);

    private static String nhap(String thongBao) {
        System.out.print(thongBao);
        String giaTri = banPhim.nextLine().trim();
        if (giaTri.isBlank()) {
            throw new IllegalArgumentException("Không được để trống.");
        }
        return giaTri;
    }

    private static Sach nhapSach(String maSach) {
        String loai = nhap("Loại sách (1 = giáo khoa, 2 = tham khảo): ");
        if (!loai.equals("1") && !loai.equals("2")) {
            throw new IllegalArgumentException("Loại sách không hợp lệ.");
        }
        String tieuDe = nhap("Tiêu đề: ");
        String tacGia = nhap("Tác giả: ");
        int namXuatBan = Integer.parseInt(nhap("Năm xuất bản: "));
        LocalDate ngayNhap = LocalDate.parse(nhap("Ngày nhập (yyyy-MM-dd): "));
        double donGia = Double.parseDouble(nhap("Đơn giá: "));
        int soLuong = Integer.parseInt(nhap("Số lượng: "));
        String nhaXuatBan = nhap("Nhà xuất bản: ");

        if (loai.equals("1")) {
            boolean sachMoi = SachGiaoKhoa.docTinhTrang(nhap("Tình trạng (1 = mới, 0 = cũ): "));
            return new SachGiaoKhoa(maSach, tieuDe, tacGia, namXuatBan,
                    ngayNhap, donGia, soLuong, nhaXuatBan, sachMoi);
        }
        double thue = Double.parseDouble(nhap("Thuế (số tiền): "));
        return new SachThamKhao(maSach, tieuDe, tacGia, namXuatBan,
                ngayNhap, donGia, soLuong, nhaXuatBan, thue);
    }

    private static void hienThiMenu() {
        System.out.println("\n===== QUẢN LÝ THƯ VIỆN SÁCH =====");
        System.out.println("1. Thêm sách");
        System.out.println("2. Sửa sách theo mã");
        System.out.println("3. Xóa sách theo mã");
        System.out.println("4. Tìm sách theo mã");
        System.out.println("5. Hiển thị danh sách");
        System.out.println("6. Thống kê tiền sách và trung bình đơn giá");
        System.out.println("7. Xuất sách giáo khoa theo nhà xuất bản");
        System.out.println("8. Ghi danh sách vào SACH.TXT");
        System.out.println("9. Đọc danh sách từ SACH.TXT");
        System.out.println("0. Thoát");
    }

    public static void main(String[] args) {
        DSSach danhSach = new DSSach();
        boolean chuaLuu = false;
        System.out.println("Danh sách ban đầu trống. Chọn 9 để đọc dữ liệu đã lưu.");
        while (true) {
            hienThiMenu();
            if (chuaLuu) {
                System.out.println("Có thay đổi chưa lưu.");
            }
            try {
                String luaChon = nhap("Chọn: ");
                switch (luaChon) {
                    case "1":
                        String maSach = nhap("Mã sách: ");
                        Sach sach = nhapSach(maSach);
                        danhSach.themSach(sach);
                        chuaLuu = true;
                        System.out.println("Đã thêm: " + sach);
                        break;
                    case "2":
                        Sach sachCu = danhSach.timSach(nhap("Mã sách cần sửa: "));
                        System.out.println("Thông tin cũ: " + sachCu);
                        Sach sachMoi = nhapSach(sachCu.getMaSach());
                        danhSach.suaSach(sachMoi);
                        chuaLuu = true;
                        System.out.println("Đã sửa: " + sachMoi);
                        break;
                    case "3":
                        danhSach.xoaSach(nhap("Mã sách cần xóa: "));
                        chuaLuu = true;
                        System.out.println("Đã xóa sách.");
                        break;
                    case "4":
                        Sach ketQua = danhSach.timSach(nhap("Mã sách cần tìm: "));
                        System.out.println(ketQua);
                        break;
                    case "5":
                        danhSach.hienThiDanhSach();
                        break;
                    case "6":
                        danhSach.thongKe();
                        break;
                    case "7":
                        danhSach.xuatGiaoKhoaTheoNhaXuatBan(nhap("Nhà xuất bản: "));
                        break;
                    case "8":
                        if (nhap("Ghi đè SACH.TXT? (1 = đồng ý): ").equals("1")) {
                            danhSach.ghiFile();
                            chuaLuu = false;
                            System.out.println("Đã ghi SACH.TXT.");
                        }
                        break;
                    case "9":
                        if (chuaLuu && !nhap("Bỏ thay đổi chưa lưu? (1 = đồng ý): ").equals("1")) {
                            break;
                        }
                        danhSach.docFile();
                        chuaLuu = false;
                        System.out.println("Đã đọc SACH.TXT.");
                        break;
                    case "0":
                        if (chuaLuu && !nhap("Thoát không lưu? (1 = đồng ý): ").equals("1")) {
                            break;
                        }
                        return;
                    default:
                        System.out.println("Vui lòng chọn từ 0 đến 9.");
                }
            } catch (NumberFormatException loi) {
                System.out.println("Sai định dạng số. Dùng dấu chấm cho phần thập phân.");
            } catch (DateTimeParseException loi) {
                System.out.println("Ngày không hợp lệ. Nhập theo mẫu 2024-09-01.");
            } catch (IllegalArgumentException loi) {
                System.out.println("Dữ liệu không hợp lệ: " + loi.getMessage());
            } catch (KhongTimThaySachException loi) {
                System.out.println(loi.getMessage());
            } catch (NoSuchElementException loi) {
                return;
            } catch (IOException loi) {
                System.out.println("Lỗi file: " + loi.getMessage());
            }
        }
    }
}
