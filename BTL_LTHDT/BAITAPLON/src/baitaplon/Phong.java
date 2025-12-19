
package baitaplon;

import java.util.Scanner;
import  java.io.Serializable;
public class Phong implements Serializable{
    private String soPhong;
    private String loai;
    private String hinhThucThue;
    private int soNgay;
    private double donGia;
    
    public Phong(String soPhong,String loai,String hinhThucThue,int soNgay,double donGia){
        this.soPhong=soPhong;
        this.loai=loai;
        this.hinhThucThue=hinhThucThue;
        this.soNgay=soNgay;
        this.donGia=donGia;
    }
    
    public Phong() {
    }
    
    public void nhapPhong(){
      Scanner sc=new Scanner(System.in);
      System.out.println("\nSo phong");
      soPhong=sc.nextLine();
      System.out.println("Loai:");
      loai=sc.nextLine(); 
      System.out.println("Hinh Thuc Thue:");
      hinhThucThue=sc.nextLine();
      System.out.println("So ngay:");
      soNgay=sc.nextInt();
      System.out.println("Don gia:");
      donGia=sc.nextDouble();
    }

    public void xuatPhong(){
      System.out.printf("%8s",soPhong);
      System.out.printf("%16s",loai);
      System.out.printf("%24s",hinhThucThue);
      System.out.printf("%32d",soNgay);
      System.out.printf("%40f",donGia);
    }

    public String getSoPhong() {
      return soPhong;
  }
    public void setSoPhong(String soPhong) {
      this.soPhong = soPhong;
  }

    public String getLoai() {
        return loai;
    }
    public void setLoai(String loai) {
        this.loai = loai;
    }

    public String getHinhThucThue() {
        return hinhThucThue;
    }
    public void setHinhThucThue(String hinhThucThue) {
        this.hinhThucThue = hinhThucThue;
    }

    public int getSoNgay()
    {
       return soNgay;
    }
    public void setSoNgay(int soNgay)
    {
      this.soNgay=soNgay;
    }

    public double getDonGia() {
      return donGia;
    }
    public void setDonGia(double donGia) {
      this.donGia=donGia;
    }

    public double tinhTienPhong()
    {
      return getSoNgay()*donGia;
    }
    @Override
    public String toString()
    {
        return "Phong"+soPhong+"-Loai:"+loai+"-Hinh thuc thue"+hinhThucThue+"-So luong:"+soNgay+"-Don gia:"+donGia;
    }
    public void suaThongTin(String loai2, String hinhThuc, int soNgayThue, double donGia2) {
    }

}
