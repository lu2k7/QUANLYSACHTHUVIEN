package bttuan11;
import java.util.ArrayList;
public class quanlysach {
    private ArrayList<sach> ds= new ArrayList<>();
    public quanlysach(){};
    public void themsach(sach s){
        if(s!=null)
            ds.add(s);
    }
    public void hienthidanhsach(){
        for(int i=0;i<ds.size();i++){
            sach x=ds.get(i);
            x.xuat();
        }
    }
    // tính tổng tiền của tất cả sách
    public double tinhtongtien(){
        double tong=0;
        for(int i=0;i<ds.size();i++){
            sach x=ds.get(i);
            tong+=x.tinhthanhtien();
        }
        return tong;
    }
}
