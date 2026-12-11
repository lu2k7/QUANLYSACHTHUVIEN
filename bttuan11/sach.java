package bttuan11;

public abstract class sach implements Ithanhtien{
    protected String masach,tensach;
    protected int soluong;
    protected double dongia;
    public sach(){};
    public sach(String mas,String tens,int soluong,double dongia){
        this.masach=mas;
        this.tensach=tens;
        this.soluong=soluong;
        this.dongia=dongia;
    }
    public String getmasach(){
        return masach;
    }
    public void xuat(){
        System.out.println("Ma: " + masach + " | Ten: " + tensach + " | SL: " + soluong + " | Gia: " + dongia);
    }
}
