
package THI;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        QUANLYNV qlnv = new QUANLYNV();
        Scanner sc = new Scanner(System.in);
        int n;
        do{
            System.out.println("***********Menu****************");
            System.out.println("1.Nhap nhan vien.");
            System.out.println("2.Xuat danh sach .");
            System.out.println("3.Tim nhan vien theo ma");
            System.out.println("4.Sap xep theo he so luong.");
            System.out.println("5.ghi file.");
            System.out.println("6.doc file.");

            n = sc.nextInt();
            switch(n){
                case 1:
                    System.out.println("Nhap so nhan vien:");
                    int soNV = Integer.parseInt(new Scanner(System.in).nextLine());
                    qlnv.inputDSNV(soNV);
                    break;
                    
                case 2:
                    qlnv.xuatDSNV();
                    break;
                    
                case 3:
                    System.out.println("Nhap ma nhan vien:");
                    String maCT = sc.nextLine();
                    qlnv.timNhanVienTheoMaNV(maCT);
                    break;
                
                case 4:
                    qlnv.sapXepNhanVienTheoLuongTangDan();
                    qlnv.xuatDSNV();
                    break;
                
                case 5:
                    qlnv.ghiFile();
                    break;
         
                case 6:
                    qlnv.docFile();
                    System.out.println("Danh sach nhan vien:");
                    qlnv.xuatDSNV();
                    break;
            }
        }while(n != 7);
    }
}
