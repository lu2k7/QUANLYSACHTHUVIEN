package quanlysach;

public class sachgiaokhoa extends sach {
    private String tinhTrang;

    public sachgiaokhoa() {}

    public sachgiaokhoa(String masach, String tensach, String nhaXuatBan,
                        String ngayNhap, double dongia, int soluong, String tinhTrang) {
        super(masach, tensach, nhaXuatBan, ngayNhap, dongia, soluong);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() { return tinhTrang; }

    public void setTinhTrang(String tinhTrang) {
        if (tinhTrang == null) {
            throw new IllegalArgumentException("Tinh trang phai la moi hoac cu!");
        }
        String t = tinhTrang.trim();
        if (t.equalsIgnoreCase("moi")) {
            this.tinhTrang = "moi";
        } else if (t.equalsIgnoreCase("cu")) {
            this.tinhTrang = "cu";
        } else {
            throw new IllegalArgumentException("Tinh trang phai la moi hoac cu!");
        }
    }

    @Override
    public void nhapThongTin() {
        super.nhapChung();
        System.out.print("Tinh trang (moi/cu): ");
        setTinhTrang(SC.nextLine());
    }

    @Override
    public double tinhthanhtien() {
        if ("moi".equalsIgnoreCase(tinhTrang)) {
            return dongia * soluong;
        }
        return dongia * soluong * 0.5;
    }

    @Override
    public String toString() {
        return "[SGK] " + super.toString() + " | Tinh trang: " + tinhTrang + " | Thanh tien: " + tinhthanhtien();
    }
}