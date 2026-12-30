package quanlysach;

public class sachthamkhao extends sach {
    private double thue;

    public sachthamkhao() {}

    public sachthamkhao(String masach, String tensach, String nhaXuatBan,
                         String ngayNhap, double dongia, int soluong, double thue) {
        super(masach, tensach, nhaXuatBan, ngayNhap, dongia, soluong);
        setThue(thue);
    }

    public double getThue() { return thue; }

    public void setThue(double thue) {
        if (thue < 0) {
            throw new IllegalArgumentException("Thue phai >= 0!");
        }
        this.thue = thue;
    }

    @Override
    public void nhapThongTin() {
        super.nhapChung();
        System.out.print("Thue (>= 0): ");
        setThue(Double.parseDouble(SC.nextLine().trim()));
    }

    @Override
    public double tinhthanhtien() {
        return dongia * soluong + thue;
    }

    @Override
    public String toString() {
        return "[STK] " + super.toString() + " | Thue: " + thue + " | Thanh tien: " + tinhthanhtien();
    }
}