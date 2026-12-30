package quanlysach;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class DSSACH {
    private ArrayList<sach> ds = new ArrayList<>();
    private final String FILE_NAME = "SACH.TXT";

    private int timViTri(String ma) {
        if (ma == null) return -1;
        String canTim = ma.trim();
        for (int i = 0; i < ds.size(); i++) {
            if (ds.get(i).getMasach().equalsIgnoreCase(canTim)) return i;
        }
        return -1;
    }

    private int nhapInt(String loi) {
        while (true) {
            try {
                System.out.print(loi);
                return Integer.parseInt(sach.SC.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Nhap so nguyen!");
            }
        }
    }

    private sach nhapMotSach(int loai, int boQuaIndex) {
        while (true) {
            try {
                sach s = (loai == 1) ? new sachgiaokhoa() : new sachthamkhao();
                s.nhapThongTin();
                for (int i = 0; i < ds.size(); i++) {
                    if (i != boQuaIndex && ds.get(i).getMasach().equalsIgnoreCase(s.getMasach())) {
                        throw new IllegalArgumentException("Trung ma sach!");
                    }
                }
                return s;
            } catch (NumberFormatException e) {
                System.out.println("Loi: Nhap sai dinh dang so! Nhap lai tu dau.");
            } catch (IllegalArgumentException e) {
                System.out.println("Loi: " + e.getMessage() + " Nhap lai tu dau.");
            }
        }
    }

    public void themSach() {
        int loai = nhapInt("1: SGK | 2: STK - Chon: ");
        if (loai != 1 && loai != 2) {
            System.out.println("Chi chon 1 hoac 2!");
            return;
        }
        int n = nhapInt("So luong sach can them: ");
        if (n <= 0) {
            System.out.println("So luong phai > 0!");
            return;
        }
        for (int i = 0; i < n; i++) {
            System.out.println("Sach thu " + (i + 1) + ":");
            ds.add(nhapMotSach(loai, -1));
        }
    }

    public void hienThi() {
        if (ds.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }
        for (int i = 0; i < ds.size(); i++) {
            ds.get(i).hienThiThongTin();
        }
    }

    public void xuatSGKTheoNXB() {
        System.out.print("Nhap NXB: ");
        String nxb = sach.SC.nextLine().trim();
        boolean co = false;
        for (int i = 0; i < ds.size(); i++) {
            sach s = ds.get(i);
            if (s instanceof sachgiaokhoa && s.getNhaXuatBan().equalsIgnoreCase(nxb)) {
                s.hienThiThongTin();
                co = true;
            }
        }
        if (!co) System.out.println("Khong co SGK cua NXB: " + nxb);
    }

    public void canhBaoTonKho() {
        int nguong = nhapInt("Nhap nguong ton toi thieu: ");
        boolean co = false;
        for (int i = 0; i < ds.size(); i++) {
            sach s = ds.get(i);
            if (s.canNhapThem(nguong)) {
                System.out.println("Can nhap bo sung: " + s.getTensach() + " | SL hien co: " + s.getSoluong());
                co = true;
            }
        }
        if (!co) System.out.println("Khong co sach nao < " + nguong);
    }

    public void timKiem() {
        System.out.print("Nhap ma can tim: ");
        String ma = sach.SC.nextLine().trim();
        try {
            int vt = timViTri(ma);
            if (vt == -1) throw new IllegalArgumentException("Khong tim thay ma: " + ma);
            ds.get(vt).hienThiThongTin();
        } catch (IllegalArgumentException e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }

    public void xoa() {
        System.out.print("Nhap ma can xoa: ");
        String ma = sach.SC.nextLine().trim();
        try {
            int vt = timViTri(ma);
            if (vt == -1) throw new IllegalArgumentException("Khong tim thay ma: " + ma);
            ds.remove(vt);
            System.out.println("Da xoa!");
        } catch (IllegalArgumentException e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }

    public void sua() {
        System.out.print("Nhap ma can sua: ");
        String ma = sach.SC.nextLine().trim();
        try {
            int vt = timViTri(ma);
            if (vt == -1) throw new IllegalArgumentException("Khong tim thay ma: " + ma);
            int loai = (ds.get(vt) instanceof sachgiaokhoa) ? 1 : 2;
            ds.set(vt, nhapMotSach(loai, vt));
            System.out.println("Da sua!");
        } catch (IllegalArgumentException e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }

    public void thongKe() {
        int demSGK = 0, demSTK = 0;
        double tongSGK = 0, tongSTK = 0, tongGiaSTK = 0;
        for (int i = 0; i < ds.size(); i++) {
            sach s = ds.get(i);
            if (s instanceof sachgiaokhoa) {
                demSGK++;
                tongSGK += s.tinhthanhtien();
            } else if (s instanceof sachthamkhao) {
                demSTK++;
                tongSTK += s.tinhthanhtien();
                tongGiaSTK += s.getDongia();
            }
        }
        double tbSTK = (demSTK == 0) ? 0 : tongGiaSTK / demSTK;
        System.out.println("SL SGK: " + demSGK + " | Tien SGK: " + tongSGK);
        System.out.println("SL STK: " + demSTK + " | Tien STK: " + tongSTK + " | TB don gia STK: " + tbSTK);
        System.out.println("Tong tien tat ca: " + (tongSGK + tongSTK));
    }

    public void ghiFile() throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (int i = 0; i < ds.size(); i++) {
                sach s = ds.get(i);
                String chung = s.getMasach() + "|" + s.getTensach() + "|" + s.getNhaXuatBan()
                        + "|" + s.getNgayNhap() + "|" + s.getDongia() + "|" + s.getSoluong();
                if (s instanceof sachgiaokhoa) {
                    bw.write("SGK|" + chung + "|" + ((sachgiaokhoa) s).getTinhTrang());
                } else if (s instanceof sachthamkhao) {
                    bw.write("STK|" + chung + "|" + ((sachthamkhao) s).getThue());
                }
                bw.newLine();
            }
        }
        System.out.println("Ghi " + FILE_NAME + " xong!");
    }

    public void docFile() throws IOException {
        File f = new File(FILE_NAME);
        if (!f.exists()) {
            System.out.println("Chua co " + FILE_NAME);
            return;
        }
        ArrayList<sach> tam = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] d = line.split("\\|");
                if (d.length < 8) throw new IllegalArgumentException("Thieu cot!");
                String loai = d[0].trim();
                String ma = d[1].trim(), ten = d[2].trim(), nxb = d[3].trim(), ngay = d[4].trim();
                double gia = Double.parseDouble(d[5].trim());
                int sl = Integer.parseInt(d[6].trim());
                if ("SGK".equals(loai)) {
                    tam.add(new sachgiaokhoa(ma, ten, nxb, ngay, gia, sl, d[7].trim()));
                } else if ("STK".equals(loai)) {
                    tam.add(new sachthamkhao(ma, ten, nxb, ngay, gia, sl, Double.parseDouble(d[7].trim())));
                } else {
                    throw new IllegalArgumentException("Sai loai sach!");
                }
            }
            ds = tam;
            System.out.println("Doc " + FILE_NAME + " xong!");
        }
    }
}