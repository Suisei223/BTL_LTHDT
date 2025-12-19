
package btlkhachsan;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class BTLKHACHSAN {
    public static void main(String[] args) {
        ArrayList<HoaDon> dshd = new ArrayList<>() ;
        int n;
        Scanner sc = new Scanner(System.in);
        do{
            System.out.println("***********Menu****************");
            System.out.println("0.Bang gia phong");
            System.out.println("1.Nhap hoa don.");
            System.out.println("2.Xuat danh sach hoa don.");
            System.out.println("3.Luu danh sach hoa don vao file HOADON.dat.");
            System.out.println("4.Doc danh sach hoa don tu file HOADON.dat.");
            System.out.println("5.Tong tien hoa don sau VAT.");
            System.out.println("6.Sua thong tin hoa don.");
            System.out.println("7.Tim kiem hoa don theo ma hoa don.");
            System.out.println("8.Sap xep tong tien hoa don sau thue VAT.");
            System.out.println("9.Xoa hoa don theo ma hoa don.");
            n = sc.nextInt();
            switch(n){
                case 0:
                    System.out.print("\nNo       Room kind             Day and night stay       Night stay");
                    System.out.print("\n1.       Standard 1            450000                	350000");
                    System.out.print("\n2.       Superior 1            500000                	400000");
                    System.out.print("\n3.       Superior 2            550000                	400000");
                    System.out.print("\n4.       Twin duluxe           550000                	400000");
                    System.out.println();
                    break;
                
                case 1: {
                    System.out.println("Nhap so hoa don:");
                    int sohd = Integer.parseInt(new Scanner(System.in).nextLine());
                    for(int i=0; i<sohd; i++) {
                        HoaDon hd = new HoaDon();
                        hd.inputHD();
                        dshd.add(hd);
                    }
                    break;
                }
                
                case 2: {
                    System.out.println("Danh sach hoa don:");
                    for (HoaDon hoaDon : dshd) {
                        hoaDon.showHD();
                    }
                    break;
                }
                
                case 3: {
                    File f = new File("HoaDon.dat");
                    try {
                        FileOutputStream fout = new FileOutputStream(f);
                        ObjectOutputStream out = new ObjectOutputStream(fout);
                        for (HoaDon hoaDon : dshd) {
                                out.writeObject(hoaDon);
                        }
                        out.flush();
                        out.close();
                    }catch(Exception e) {
                        e.printStackTrace();
                    }finally {
                        System.out.println("Ghi file thanh cong..");
                    }
                    break;
                }
                
                case 4: {
                    dshd = new ArrayList<>();
                    try {
                        FileInputStream fin = new FileInputStream("HoaDon.dat");
                        ObjectInputStream in = new ObjectInputStream(fin);
                        HoaDon hd;
                        while((hd = (HoaDon)in.readObject()) != null) {
                                dshd.add(hd);
                        }
                        in.close();
                    }catch (EOFException e) {
                        System.out.println("Da doc het file");
                    }catch (FileNotFoundException e) {
                        System.err.println("Khong tim thay file");
                    }catch (IOException e) {
                        System.err.println("Loi doc file");
                    }catch (ClassNotFoundException e) {
                        System.err.println("Loi dinh dang file");
                    }
                        System.out.println("Danh sach hoa don:\n");
                    for (int i = 0;i<dshd.size();++i) {
                        System.out.println("Hoa don thu "+(i+1)+":");
                        dshd.get(i).showHD();
                        System.out.println("**********************");
                    }
                    break;
                }
                
                case 5: {
                    System.out.println("Nhap ma hoa don can tinh tong tien:");
                    String mahd = sc.next();
                    double tongTienHD = 0;
                    for (HoaDon hoaDon : dshd) {
                            if (hoaDon.getMaHD().equalsIgnoreCase(mahd)) {
                                     tongTienHD = hoaDon.tinhTongHoaDonSauThue();
                            }
                    }
                    System.out.println("Tong tien hoa don:"+tongTienHD);
                    break;
                }
                
                case 6:
                    System.out.println("Nhap ma hoa don can sua: ");
                    String billCode = sc.next();
                    for (HoaDon hoaDon : dshd) {
                        if (hoaDon.getMaHD().equals(billCode)) {
                            System.out.println("Thong tin hoa don can sua: ");
                            hoaDon.showHD();
                            System.out.println("Nhap thong tin moi: ");			           			           
                            System.out.print("Nhap so tien khuyen mai: ");
                            double khuyenMai = sc.nextDouble();
                            hoaDon.setKhuyenMai(khuyenMai);
                            hoaDon.tinhTongHoaDonSauThue();
                            hoaDon.suaThongTinPhong();
                            hoaDon.suaThongTinDV();
                            System.out.println();
                        }      
                    }
                    break;
                    
                case 7: 
                    System.out.println("Nhap ma hoa don can tim:");
                    String maHD = sc.next();
                    boolean check = false;
                    for (HoaDon hoaDon : dshd) {
                        if(hoaDon.getMaHD().equalsIgnoreCase(maHD)) {
                            System.out.println("Tim thay hoa don!!");
                            hoaDon.showHD();
                            check = true;
                            break;
                        }
                    }
                    if(!check) {
                        System.out.println("Khong tim thay hoa don co ma "+maHD);
                    }
                    break;
                    
                case 8:
                    Comparator<HoaDon> hoaDonComparator = new Comparator<HoaDon>() {
                    @Override
                    public int compare(HoaDon hd1, HoaDon hd2) {
                    double tongTien1 = hd1.tinhTongHoaDonSauThue();
                    double tongTien2 = hd2.tinhTongHoaDonSauThue();
                    return Double.compare(tongTien1, tongTien2);
                    }
                    };
                    Collections.sort(dshd, hoaDonComparator);
                    break;
                    
                case 9:
                    System.out.print("Nhap ma hoa don can xoa: ");
                    boolean found = false;
                    String maHoaDon = new Scanner(System.in).nextLine();
                    for (HoaDon hd : dshd) {
                        if (hd.getMaHD().equals(maHoaDon)) {
                            found = true;
                            dshd.remove(hd);
                            break;
                        }
                    }
                    if(!found)
                        System.out.println("Khong tim thay hoa don co ma " + maHoaDon);
                    break;
            }
        }while(n!=12);
    }
}
