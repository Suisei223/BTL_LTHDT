
package baitaplon;

import java.util.Scanner;
import java.io.Serializable;

public class Person implements Serializable{
    private String hoTen;
    private String ngaySinh;
    private String gioiTinh;
    public Person(String hoTen,String ngaySinh,String gioiTinh)
    {
        this.hoTen=hoTen;
        this.ngaySinh=ngaySinh;
        this.gioiTinh=gioiTinh;
    }
    public Person() {
        }
    public void nhap(){
        Scanner sc=new Scanner(System.in);
        System.out.println("\nNhap ho ten:");
        hoTen=sc.nextLine();
        System.out.println("Nhap ngay sinh(dd/mm/yy):");
        ngaySinh=sc.nextLine(); 
        System.out.println("Nhap gioi tinh(nam/nu/khac):");
        gioiTinh=sc.nextLine();
    }

    public void xuat(){
        System.out.printf("%8s",hoTen);
        System.out.printf("%16s",ngaySinh);
        System.out.printf("%24s",gioiTinh);
    }

    public void setHoTen(String hoTen){
        this.hoTen=hoTen;
    }
    
    public String getHoTen(){
        return hoTen;
    }

    public void setNgaySinh(String ngaySinh)
    {
      this.ngaySinh=ngaySinh;
    }
    public String getNgaySinh()
    {
      return ngaySinh;
    }

    public void setGioiTinh(String gioiTinh)
    {
      this.gioiTinh=gioiTinh;
    }
    public String getGioiTinh()
    {
      return gioiTinh;
    }

    @Override
    public String toString()
    {
        return "Ho va ten:"+hoTen+"Ngay Sinh:"+ngaySinh+"Gioi tinh:"+gioiTinh;
    }
}
