
package btlkhachsan;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Scanner;

public class HoaDon implements Serializable{
    private String maHD;
    private String ngayLap;
    private double tamUng;
    private double khuyenMai;
    ArrayList<Phong> lstPhong;
    ArrayList<DichVu> lstDV;
    
    public HoaDon(String maHD,String ngayLap,double tamUng,double khuyenMai) {
        this.maHD=maHD;
        this.ngayLap=ngayLap;
        this.tamUng=tamUng;
        this.khuyenMai=khuyenMai;
    }

    public HoaDon() {
    }
    
    //nhập hóa đơn
    public void inputHD() {
        Scanner sc=new Scanner(System.in);
        Khach khach=new Khach();
        System.out.println("Ma hoa don:");
        maHD=sc.nextLine();
        System.out.println("Ngay lap:");
        ngayLap=sc.nextLine();
        khach.inputKH();
        System.out.println("Tam ung:");
        tamUng=sc.nextDouble();
        System.out.println("Khuyen mai:");
        khuyenMai=sc.nextDouble();
        System.out.println("So luong phong:");
        int n=sc.nextInt();
        lstPhong= new ArrayList<Phong>();
        for(int i=0; i<n; i++){
            Phong phong = new Phong();
            phong.inputPhong();
            lstPhong.add(phong);
        }
        System.out.println("So luong dich vu:");
        int m=sc.nextInt();
        lstDV=new ArrayList<DichVu>();
        for(int j=0;j<m;j++){
            DichVu dv=new DichVu();
            dv.inputDV();
            lstDV.add(dv);
        }
    }
    
    //xuất ds hóa đơn
    public void showHD() {
        System.out.println("\nMa hoa don:"+maHD);
        System.out.println("Ngay lap:"+ngayLap);
        System.out.println("Tam ung:"+tamUng);
        System.out.println("Khuyen mai:"+khuyenMai);
        System.out.println("----------------------------------------------------------------------------------------------------------------------------");
        System.out.println("********DANH SACH PHONG**********");
        for(int i=0;i<lstPhong.size();i++) {
            lstPhong.get(i).showPhong();
        }
        System.out.println("\n*******DANH SACH DICH VU**********");
        for(int j=0;j<lstDV.size();j++){
            lstDV.get(j).showDV();
        }
    }
    
    //Tổng tiền phòng
    public double tongTienPhong(){
        double tong=0;
        for(Phong phong : lstPhong) {
            tong += phong.getDonGia() * phong.getSoNgay();
        }
        return tong;
    }
    
    //tính tổng tiền dv
    public double tongTienDV(){
        double tong=0;
        for(DichVu dv : lstDV) {
            tong += dv.getDonGia() * dv.getSoLuong();
        }
        return tong;
    }
    
    //Tổng tiền hóa đơn
    public double tinhTongHoaDon() {
        double tongTienDV = tongTienPhong();
        double tongTienPhong = tongTienDV();
        double tongHoaDon = tongTienDV + tongTienPhong - tamUng - khuyenMai;
        return tongHoaDon;
    }
    
    //Tổng hóa đơn có tính thuế
    public double tinhTongHoaDonSauThue() {
        double tongHoaDonTruocThue = tinhTongHoaDon();
        double tiLeThue = 10;
        double tongHoaDonSauThue = tongHoaDonTruocThue + (tongHoaDonTruocThue * tiLeThue / 100);
        return tongHoaDonSauThue;
    }
    
    //Sua thong tin phong
    public void suaThongTinPhong() {
    	Scanner sc = new Scanner(System.in);
    	System.out.println("Nhap so phong can sua:");String soPhong = sc.nextLine();
    	for (Phong phong : lstPhong) {
            if (phong.getSoPhong().equals(soPhong)) {
                System.out.println("Nhap loai phong:");String loaiPhong = sc.nextLine();
                phong.setLoai(loaiPhong);
                System.out.println("Nhap hinh thuc thue:");String hinhThucThue = sc.nextLine();
                phong.setHinhThucThue(hinhThucThue);
                System.out.println("Nhap so ngay thue:");int soNgayThue = Integer.parseInt(sc.nextLine());
                phong.setSoNgay(soNgayThue);
                System.out.println("Nhap don gia:");double donGia = Double.parseDouble(sc.nextLine());
                phong.setDonGia(donGia);
                return;
            }
        }
    	System.out.println("Khong tim thay phong so: " +soPhong);
    }
    
    //Sửa thông tin dịch vụ
    public void suaThongTinDV() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap ma dich vu:");String maDV = sc.nextLine();
        for (DichVu dv : lstDV) {
            if (dv.getMaDV().equals(maDV)) {
                System.out.println("Nhap ten dich vu:");String tenDV = sc.nextLine();
                dv.setTenDV(tenDV);
                System.out.println("Nhap so luong:");int soLuong = Integer.parseInt(sc.nextLine());
                dv.setSoLuong(soLuong);
                System.out.println("Nhap don gia:");double donGia = Double.parseDouble(sc.nextLine());
                dv.setDonGia(donGia);
                return;
            }
        }
        System.out.println("Khong tim thay dich vu co ma " + maDV);
    }
    
    //Xoa thong tin phong
    public void xoaPhong(String soPhong) {
        for (Phong phong : lstPhong) {
            if (phong.getSoPhong().equals(soPhong)) {
                lstPhong.remove(phong);
                System.out.println("Da xoa phong co so:" + soPhong);
                return;
            }
        }
        System.out.println("Khong tim thay phong co so:" + soPhong);
    }


    //Xoa thong tin dich vu 
    public void xoaDV(String maDV) {
        for (DichVu dv : lstDV) {
            if (dv.getMaDV().equals(maDV)) {
                lstDV.remove(dv);
                System.out.println("Da xoa dich vu co ma:" + maDV);
                return;
            }
        }
        System.out.println("Khong tim thay dich vu co ma:" + maDV);
    }
    
    @Override
    public String toString(){
        return "Ma hoa don:"+maHD+"Ngay lap"+ngayLap+"Tam ung"+tamUng+"Khuyen mai:"+khuyenMai;
    }
    
    public Phong[] getDsPhong() {
        return null;
    }

    public String getMaHD() {
        return maHD;
    }

    public void setMaHD(String maHD) {
        this.maHD = maHD;
    }

    public String getNgayLap() {
        return ngayLap;
    }

    public void setNgayLap(String ngayLap) {
        this.ngayLap = ngayLap;
    }

    public double getTamUng() {
        return tamUng;
    }

    public void setTamUng(double tamUng) {
        this.tamUng = tamUng;
    }

    public double getKhuyenMai() {
        return khuyenMai;
    }

    public void setKhuyenMai(double khuyenMai) {
        this.khuyenMai = khuyenMai;
    }
    
    
}
