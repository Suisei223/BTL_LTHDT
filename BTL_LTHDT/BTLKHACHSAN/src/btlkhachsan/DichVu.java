
package btlkhachsan;

import java.io.Serializable;
import java.util.Scanner;

public class DichVu implements Serializable{
    private String maDV;
    private String tenDV;
    private int soLuong;
    private double donGia;

    public DichVu(String maDV, String tenDV, int soLuong, double donGia) {
        this.maDV = maDV;
        this.tenDV = tenDV;
        this.soLuong = soLuong;
        this.donGia = donGia;
    }

    public DichVu() {
    }
    
    public void inputDV() {
        Scanner sc=new Scanner(System.in);
        System.out.println("\nMa dich vu:");
        maDV=sc.nextLine();
        System.out.println("Ten dich vu:");
        tenDV=sc.nextLine(); 
        System.out.println("So luong:");
        soLuong=sc.nextInt();
        System.out.println("Don gia:");
        donGia=sc.nextDouble();
    }

    
    public void showDV() {
        System.out.printf("%8s",maDV);
        System.out.printf("%16s",tenDV);
        System.out.printf("%24d",soLuong);
        System.out.printf("%32f",donGia);
    }
    
    public double tinhTienDV() {
       return soLuong*donGia;
    }

    public String getMaDV() {
        return maDV;
    }

    public void setMaDV(String maDV) {
        this.maDV = maDV;
    }

    public String getTenDV() {
        return tenDV;
    }

    public void setTenDV(String tenDV) {
        this.tenDV = tenDV;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    @Override
    public String toString() {
        return "DichVu{" + "Ma dich vu:" + maDV + ", Ten dich vu:" + tenDV + ", So luong:" + soLuong + ", Don gia:" + donGia + '}';
    }
    
}
