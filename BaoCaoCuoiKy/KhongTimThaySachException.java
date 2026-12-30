public class KhongTimThaySachException extends Exception {
    private static final long serialVersionUID = 1L;

    public KhongTimThaySachException(String maSach) {
        super("Không tìm thấy sách có mã " + maSach);
    }
}
