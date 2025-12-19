
package baitaplon;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.io.IOException;
import java.io.*;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class BAITAPLON {
    static ArrayList<HoaDon> lstHD;
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        int n;
        Scanner sc=new Scanner(System.in);
        do {
        System.out.println("*****************MENU*****************");
        System.out.println("Vui long nhan 0 de xem bang gia phong!!!");
        System.out.println("1.NHAP DANH SACH HOA DON");
        System.out.println("2.XUAT DANH SACH HOA DON");
        System.out.println("3.LUU DANH SACH HOA DON");
        System.out.println("4.DOC DANH SACH HOA DON");
        System.out.println("5.TONG TIEN CAC HOA DON SAU VAT");
        System.out.println("6.SUA THONG TIN HOA DON");
        System.out.println("7.TIM KIEM HOA DON THEO MA");
        System.out.println("8.XOA HOA DON THEO MA");
        System.out.println("9.SAP XEP TONG TIEN HOA DON SAU VAT");
        System.out.println("10.Exit");
        System.out.println("Vui long nhap cac lua chon!!!");
        n=sc.nextInt();
        switch(n)
        {
            case 0:
             ///menu bang gia phong
            System.out.print("Xin moi quy khach hang tham khao gia phong!!!");
            System.out.print("\n***********************TIGON HOTEL***********************");
            System.out.print("\nDear customer");
            System.out.print("\nTigon Hotel would like to send you the room price list as follows:");
            System.out.print("\nNo       Room kind             Day and night         Overnight");
            System.out.print("\n1.       Standard 1            450000                350000");
            System.out.print("\n2.       Superior 1            500000                400000");
            System.out.print("\n3.       Superior 2            550000                400000");
            System.out.print("\n4.       Twin duluxe           550000                400000");
            System.out.print("\nRoom rate does not breakfast and Tax");
            System.out.print("\nContact:0333963004, hotline:0779322413");
            System.out.print("\nEmail:Phuc22604@gmail.com");
            System.out.print("\nTIGON HOTEL");
            break;

            case 1:
            //Nhap danh sach hoa don
            {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Nhap so luong hoa don: ");
            n = scanner.nextInt();
            lstHD =new ArrayList<HoaDon>();
            for (int i = 0; i < n; i++) {
                HoaDon hd = new HoaDon();
                System.out.println("Nhap thong tin hoa don thu " + (i+1) + ":");
                hd.nhapHD();
                lstHD.add(hd);
            }
            }

            case 2:
            //Xuat danh sach hoa don
            { 
                System.out.println("**************DANH SACH HOA DON*************");
                for (HoaDon hd : lstHD) {
                    hd.xuatHD();  
            }
            }

            case 3:
            //Luu danh sach hoa don
            {
                File f=new File("hoadon.dat");
                FileOutputStream fos = new FileOutputStream(f);
                ObjectOutputStream oos = new ObjectOutputStream(fos);
                oos.writeObject(lstHD);
                oos.close();
                fos.close();
                System.out.println("\nDa luu danh sach vao file hoadon.dat");
                break;
                }

            case 4:
             //Doc danh sach hoa don

        {
            File f=new File("hoadon.dat");
            FileInputStream fileIn = new FileInputStream("hoadon.dat");
            ObjectInputStream in = new ObjectInputStream(fileIn);
            lstHD = new ArrayList<>();
            lstHD = (ArrayList<HoaDon>) in.readObject();
            in.close();
            fileIn.close();
            System.out.println("\nDa doc danh sach hoa don tu file hoadon.dat");
            break;
        } 

            case 5:
            //Tong tien hoa don sau thue
            {  
                double tongTien = 0;
                for (HoaDon hd : lstHD) {
                    tongTien += hd.tinhTongHoaDonSauThue();
                }
                System.out.println("\nTong tien hoa don sau thue la:"+tongTien);
            }

            case 6:
            //Sua thong tin hoa don
            {
                System.out.print("\nNhap ma hoa don can sua: ");
                String maHoaDon = sc.nextLine();
                for (HoaDon hoaDon : lstHD) {
                    if (hoaDon.getMaHD().equals(maHoaDon)) {
                        System.out.println("Thong tin hoa don can sua: ");
                        hoaDon.xuatHD();
                        System.out.println("Nhap thong tin moi: ");
                        System.out.print("Nhap ngay lap hoa don (dd/mm/yyyy): ");
                        String ngayLap = sc.nextLine();
                        hoaDon.setNgayLap(ngayLap);
                        System.out.print("Nhap so tien tam ung: ");
                        double tamUng = sc.nextDouble();
                        hoaDon.setTamUng(tamUng);
                        System.out.print("Nhap so tien khuyen mai: ");
                        double khuyenMai = sc.nextDouble();
                        hoaDon.setKhuyenMai(khuyenMai);
                        hoaDon.tinhTongHoaDonSauThue();
                        hoaDon.suaThongTinPhong();
                        hoaDon.suaThongTinDV();
                        System.out.println("Da sua hoa don thanh cong!");
                        return;
            }
        }
        System.out.println("Khong tim thay hoa don co ma " + maHoaDon);
            }

            case 7:
            //Tim kiem hoa don theo ma
            {
            System.out.print("Nhap ma hoa don can tim kiem: ");
            String maHD = sc.nextLine();
            boolean found = false;
            for (HoaDon hd : lstHD) {
            if (hd.getMaHD().equals(maHD)) {
                hd.xuatHD();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Khong tim thay hoa don co ma " + maHD);
        }
    }

            case 8:
            //Xoa hoa don theo ma
            {
                Scanner scanner = new Scanner(System.in);
                System.out.print("Nhap ma hoa don can xoa: ");
                String maHD = scanner.nextLine();
                for (HoaDon hd : lstHD) {
                    if (hd.getMaHD().equals(maHD)) {
                        lstHD.remove(hd);
                        System.out.println("Da xoa hoa don thanh cong!");
                        return;
                    }
                }
                System.out.println("Khong tim thay hoa don co ma " + maHD);
            }
            break;

            case 9:
            //Sap xep tong tien hoa don sau chiết khau sau VAT
            {
             Comparator<HoaDon> hoaDonComparator = new Comparator<HoaDon>() {
                @Override
                public int compare(HoaDon hd1, HoaDon hd2) {
                double tongTien1 = hd1.tinhTongHoaDonSauThue();
                double tongTien2 = hd2.tinhTongHoaDonSauThue();
                return Double.compare(tongTien1, tongTien2);
               }
              };
                  Collections.sort(lstHD, hoaDonComparator);
            }
          break;

          default:
          System.out.println("Lua chon khong hop le!!!!Vui long chon lai");
          break;
    }
    }
        while(n!=12);
    }  
    }
    

