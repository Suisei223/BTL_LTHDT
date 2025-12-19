
package baitaplon;

import java.util.Scanner;
import java.io.Serializable;

public class NhanVien extends Person implements Serializable
{
    private String maNV;
    private String viTriLam;
    public NhanVien(String maNV,String viTriLam)
    {
        super();
        this.maNV=maNV;
        this.viTriLam=viTriLam;
    }
    
    public void nhapNV()
    {
        Scanner sc=new Scanner(System.in);
        super.nhap();
        System.out.println("Ma nhan vien:");
        maNV=sc.nextLine();
        System.out.println("Vi tri viec lam:");
        viTriLam=sc.nextLine();
    }

    public void xuatNV()
    {
        super.xuat();
        System.out.printf("%8s",maNV);
        System.out.printf("%16s",viTriLam);
    }

    public String getMaNV()
    {
        return maNV;
    }
    public void setMaNV(String maNV)
    {
        this.maNV=maNV;
    }

    public String getViTriLam()
    {
        return viTriLam;
    }
    public void setViTriLam(String viTriLam)
    {
        this.viTriLam=viTriLam;
    }

}
