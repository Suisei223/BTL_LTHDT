
package btlkhachsan;

import java.util.Scanner;

public class Person {
    private String hoTen;
    private String ngaySinh;
    private String gioiTinh;
    Scanner sc = new Scanner(System.in);

    public Person(String hoTen, String ngaySinh, String gioiTinh) {
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.gioiTinh = gioiTinh;
    }

    public Person() {
    }
    
    public void input(){
        System.out.println("\nNhap ho ten:");
        hoTen=sc.nextLine();
        System.out.println("Nhap ngay sinh(dd/mm/yy):");
        ngaySinh=sc.nextLine(); 
        System.out.println("Nhap gioi tinh(nam/nu/khac):");
        gioiTinh=sc.nextLine();
    }
    
    public void show(){
        System.out.printf("%8s",hoTen);
        System.out.printf("%16s",ngaySinh);
        System.out.printf("%24s",gioiTinh);
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(String ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    @Override
    public String toString() {
        return "Ho va ten:"+hoTen+"Ngay Sinh:"+ngaySinh+"Gioi tinh:"+gioiTinh;
    }
}
