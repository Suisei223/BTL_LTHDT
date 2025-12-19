
package baitaplon;

import java.util.Scanner;
import java.io.Serializable;
public class DichVu implements Serializable{
    private String maDV;
    private String tenDV;
    private int soLuong;
    private double donGia;
    public DichVu(String maDV,String tenDV,int soLuong,double donGia)
    {
      this.maDV=maDV;
      this.tenDV=tenDV;
      this.soLuong=soLuong;
      this.donGia=donGia;
    }
    public DichVu()
    {
    }
    public void nhapDV()
    {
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

    public void xuatDV()
    {
      System.out.printf("%8s",maDV);
      System.out.printf("%16s",tenDV);
      System.out.printf("%24d",soLuong);
      System.out.printf("%32f",donGia);
    }

    public void setMaDV(String maDV)
    {
        this.maDV=maDV;
    }
    public String getMaDV()
    {
        return maDV;
    }

    public void setTenDV(String tenDV)
    {
      this.tenDV=tenDV;
    }
    public String getTenDV()
    {
      return tenDV;
    }

    public void setSoLuong(int soLuong)
    {
      this.soLuong=soLuong;
    }
    public int getSoLuong()
    {
      return soLuong;
    }

    public void setDonGia(double donGia)
    {
      this.donGia=donGia;
    }
    public double getDonGia()
    {
      return donGia;
    } 

    public double tinhTienDV()
    {
       return soLuong*donGia;
    }

    @Override
    public String toString()
    {
        return "Ma dich vu:"+maDV+"Ten dich vu:"+tenDV+"So Luong:"+soLuong+"Don gia:"+donGia;
    }
}
