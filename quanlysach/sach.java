package quanlysach;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Year;
import java.util.Date;
import java.util.Scanner;

public abstract class sach implements Ithanhtien {
    protected static final Scanner SC = new Scanner(System.in);
    protected static final SimpleDateFormat SDF = new SimpleDateFormat("dd/MM/yyyy");

    static {
        SDF.setLenient(false);
    }

    protected String masach;
    protected String tensach;
    protected String nhaXuatBan;
    protected String ngayNhap;
    protected double dongia;
    protected int soluong;

    public sach() {}

    public sach(String masach, String tensach, String nhaXuatBan,
                String ngayNhap, double dongia, int soluong) {
        setMasach(masach);
        setTensach(tensach);
        setNhaXuatBan(nhaXuatBan);
        setNgayNhap(ngayNhap);
        setDongia(dongia);
        setSoluong(soluong);
    }

    public String getMasach() { return masach; }
    public String getTensach() { return tensach; }
    public String getNhaXuatBan() { return nhaXuatBan; }
    public String getNgayNhap() { return ngayNhap; }
    public double getDongia() { return dongia; }
    public int getSoluong() { return soluong; }

    public void setMasach(String masach) {
        if (masach == null || masach.trim().isEmpty()) {
            throw new IllegalArgumentException("Ma sach khong duoc rong!");
        }
        this.masach = masach.trim();
    }

    public void setTensach(String tensach) {
        if (tensach == null || tensach.trim().isEmpty()) {
            throw new IllegalArgumentException("Ten sach khong duoc rong!");
        }
        this.tensach = tensach.trim();
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        if (nhaXuatBan == null || nhaXuatBan.trim().isEmpty()) {
            throw new IllegalArgumentException("NXB khong duoc rong!");
        }
        this.nhaXuatBan = nhaXuatBan.trim();
    }

    public void setNgayNhap(String ngayNhap) {
        if (ngayNhap == null || ngayNhap.trim().isEmpty() || ngayNhap.trim().equalsIgnoreCase("None")) {
            this.ngayNhap = "None";
            return;
        }
        String s = ngayNhap.trim();
        try {
            Date d = SDF.parse(s);
            Date homNay = new Date();
            int nam = Integer.parseInt(s.substring(s.length() - 4));
            int namNay = Year.now().getValue();
            if (nam < 1900 || nam > namNay || d.after(homNay)) {
                throw new IllegalArgumentException("Ngay nhap khong hop le!");
            }
            this.ngayNhap = s;
        } catch (ParseException e) {
            throw new IllegalArgumentException("Ngay nhap phai theo dang dd/MM/yyyy!");
        }
    }

    public void setDongia(double dongia) {
        if (dongia <= 0) {
            throw new IllegalArgumentException("Don gia phai > 0!");
        }
        this.dongia = dongia;
    }

    public void setSoluong(int soluong) {
        if (soluong <= 0) {
            throw new IllegalArgumentException("So luong phai > 0!");
        }
        this.soluong = soluong;
    }

    public boolean canNhapThem(int nguong) {
        return soluong < nguong;
    }

    public abstract void nhapThongTin();

    public void hienThiThongTin() {
        System.out.println(toString());
    }

    protected void nhapChung() {
        System.out.print("Ma sach: ");
        setMasach(SC.nextLine());
        System.out.print("Ten sach: ");
        setTensach(SC.nextLine());
        System.out.print("NXB: ");
        setNhaXuatBan(SC.nextLine());
        System.out.print("Ngay nhap (dd/MM/yyyy hoac None): ");
        setNgayNhap(SC.nextLine());
        System.out.print("Don gia: ");
        setDongia(Double.parseDouble(SC.nextLine().trim()));
        System.out.print("So luong: ");
        setSoluong(Integer.parseInt(SC.nextLine().trim()));
    }

    @Override
    public String toString() {
        return "Ma: " + masach + " | Ten: " + tensach + " | NXB: " + nhaXuatBan
                + " | Ngay nhap: " + ngayNhap + " | SL: " + soluong + " | Gia: " + dongia;
    }
}