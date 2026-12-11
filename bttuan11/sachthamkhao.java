package bttuan11;

public class sachthamkhao extends sach {
    private double thue;

    public sachthamkhao() {
    }

    public sachthamkhao(String maSach, String tenSach, int soLuong, double donGia, double thue) {
        super(maSach, tenSach, soLuong, donGia);
        this.thue = thue;
    }

    @Override
    public double tinhthanhtien() {
        return soluong * dongia + thue;
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.println(" | Thue: " + thue + " | Thanh tien: " + tinhthanhtien());
    }
}
