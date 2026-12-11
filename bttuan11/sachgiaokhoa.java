package bttuan11;

public class sachgiaokhoa extends sach {
    private String tinhTrang; 
    public sachgiaokhoa() {
    }
    public sachgiaokhoa(String maSach, String tenSach, int soLuong, double donGia, String tinhTrang) {
        super(maSach, tenSach, soLuong, donGia);
        this.tinhTrang = tinhTrang;
    }
    @Override
    public double tinhthanhtien() {
        if (tinhTrang != null && tinhTrang.equalsIgnoreCase("moi")) {
            return soluong * dongia;
        }
        return soluong * dongia * 0.5;
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.println(" | Tinh trang: " + tinhTrang + " | Thanh tien: " + tinhthanhtien());
    }
}
