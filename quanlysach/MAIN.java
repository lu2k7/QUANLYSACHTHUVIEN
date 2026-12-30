package quanlysach;

import java.io.IOException;

public class MAIN {
    public static void main(String[] args) {
        DSSACH ql = new DSSACH();
        String tiepTuc = "y";

        do {
            System.out.println("\n1.Them  2.Hien thi  3.Loc SGK theo NXB  4.Tim  5.Xoa  6.Sua");
            System.out.println("7.Thong ke  8.Canh bao ton kho  9.Ghi file  10.Doc file  0.Thoat");
            System.out.print("Chon: ");
            int chon;
            try {
                chon = Integer.parseInt(sach.SC.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Nhap so!");
                System.out.print("Nhap y de tiep tuc, khac y de dung: ");
                tiepTuc = sach.SC.nextLine().trim();
                continue;
            }

            try {
                switch (chon) {
                    case 1: ql.themSach(); break;
                    case 2: ql.hienThi(); break;
                    case 3: ql.xuatSGKTheoNXB(); break;
                    case 4: ql.timKiem(); break;
                    case 5: ql.xoa(); break;
                    case 6: ql.sua(); break;
                    case 7: ql.thongKe(); break;
                    case 8: ql.canhBaoTonKho(); break;
                    case 9: ql.ghiFile(); break;
                    case 10: ql.docFile(); break;
                    case 0:
                        System.out.println("Thoat!");
                        return;
                    default:
                        System.out.println("Sai lua chon!");
                }
            } catch (IOException | IllegalArgumentException e) {
                System.out.println("Loi: " + e.getMessage());
            }

            System.out.print("Nhap y de tiep tuc, khac y de dung: ");
            tiepTuc = sach.SC.nextLine().trim();
        } while (tiepTuc.equalsIgnoreCase("y"));

        System.out.println("Dung chuong trinh!");
    }
}