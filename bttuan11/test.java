package bttuan11;

public class test {
    public static void main(String[] args) {
        quanlysach tv = new quanlysach();
        tv.themsach(new sachgiaokhoa("SGK01", "Toan 12", 10, 20000, "moi"));
        tv.themsach(new sachgiaokhoa("SGK02", "Van 12", 5, 20000, "cu"));
        tv.themsach(new sachthamkhao("STK01", "Lap trinh Java", 4, 50000, 15000));
        tv.hienthidanhsach();
        System.out.println("Tong tien tat ca sach trong thu vien: " + tv.tinhtongtien());
    }
}
