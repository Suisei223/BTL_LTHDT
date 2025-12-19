
package btlkhachsan;

import java.io.Serializable;
import java.util.Scanner;

public class THI_MORONG extends Person implements Serializable{
    private String maNV;
    private double hesoLuong;

    public THI_MORONG(String maNV, int hesoLuong) {
        super();
        this.maNV = maNV;
        this.hesoLuong = hesoLuong;
    }
    
    public THI_MORONG() {
    }
    
    public void inputNV(){
        Scanner sc=new Scanner(System.in);
        super.input();
        System.out.println("Ma nhan vien:");
        maNV=sc.nextLine();
        System.out.println("He so luong:");
        hesoLuong=sc.nextDouble();
    }
    
    public void showNV(){
        super.show();
        System.out.printf("%8s",maNV);
        System.out.printf("%10f",hesoLuong);
    }

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public double getHesoLuong() {
        return hesoLuong;
    }

    public void setHesoLuong(double hesoLuong) {
        this.hesoLuong = hesoLuong;
    }
    
}


