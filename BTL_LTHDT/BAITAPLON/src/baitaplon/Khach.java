 
package baitaplon;

import java.util.Scanner;
import java.io.Serializable;

public class Khach extends Person implements Serializable
{
    private String maKH;
    private String maSoThue;
    private String quocTich;
    private String diaChi;
    private String queQuan;

    public Khach(String maKH,String maSoThue,String quocTich,String diaChi,String queQuan)
    {
       super();
       this.maKH=maKH;
       this.maSoThue=maSoThue;
       this.quocTich=quocTich;
       this.diaChi=diaChi;
       this.queQuan=queQuan;   
    }
    public Khach()
    {
    }
    public void nhapKH()
    {    
        Scanner sc=new Scanner(System.in);
        super.nhap();
        System.out.println("Ma khach hang:");
        maKH=sc.nextLine();
        System.out.println("Ma so thue:");
        maSoThue=sc.nextLine();
        System.out.println("Quoc tich:");
        quocTich=sc.nextLine();
        System.out.println("Dia chi:");
        diaChi=sc.nextLine();
        System.out.println("Que quan:");
        queQuan=sc.nextLine();
    }

    public void xuatKH()
    {
        System.out.printf("%8s",maKH);
        System.out.printf("%16s",maSoThue);
        System.out.printf("%24s",quocTich);
        System.out.printf("%32s",diaChi);
        System.out.printf("%40s",queQuan);
    }

    public void setMaKH(String maKH)
    {
          this.maKH=maKH;
    }
    public String getMaKH()
    {
        return maKH;
    }

    public void setMaSoThue(String maSoThue)
    {
        this.maSoThue=maSoThue;
    }
    public String getMaSoThue()
    {
        return maSoThue;
    }

    public void setQuocTich(String quocTich)
    {
        this.quocTich=quocTich;
    }
    public String getQuocTich()
    {
        return quocTich;
    }

    public void setDiaChi(String diaChi)
    {
        this.diaChi=diaChi;
    }
    public String getDiachi()
    {
        return diaChi;
    }

    public void setQueQuan(String queQuan)
    {
        this.queQuan=queQuan;
    }
    public String getQueQuan()
    {
        return queQuan;
    }
}

