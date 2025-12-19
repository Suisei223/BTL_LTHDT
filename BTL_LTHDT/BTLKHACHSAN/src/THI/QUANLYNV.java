
package THI;

import btlkhachsan.THI_MORONG;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class QUANLYNV implements Serializable{
    static ArrayList<THI_MORONG> dsnv = new ArrayList<>();
    
    public void inputDSNV(int n) {
        for(int i = 0;i<n;++i) {
            System.out.println("Nhap nhan vien thu "+(i+1)+":");
            THI_MORONG nv = new THI_MORONG();
            nv.inputNV();
            dsnv.add(nv);
            System.out.println("******************************");
        }
    }
     
    public void xuatDSNV() {
        for (THI_MORONG nhanVien : dsnv) {
            nhanVien.showNV();
            System.out.println();
        }
    }
    
    public void timNhanVienTheoMaNV(String maNV) {
        boolean check = false;
        for (THI_MORONG nhanVien : dsnv) {
            if(nhanVien.getMaNV().equalsIgnoreCase(maNV)) {
                check = true;
                System.out.println("Tim thay nhan vien co ma "+maNV+":");
                nhanVien.showNV();
                break;
            }
        }
        if(!check) {
            System.out.println("Khong tim thay nhan vien co ma "+maNV);
        }
    }
    
    public void sapXepNhanVienTheoLuongTangDan() {
        Collections.sort(dsnv, new Comparator<THI_MORONG>() {
            @Override
            public int compare(THI_MORONG nv1, THI_MORONG nv2) {
                return Double.compare(nv1.getHesoLuong(),nv2.getHesoLuong());
            }
        });
    }
    
    public void ghiFile() {
        File f = new File("NhanVien.dat");
        try {
            FileOutputStream  fout = new FileOutputStream(f);
            ObjectOutputStream out = new ObjectOutputStream(fout);
            for (THI_MORONG nhanVien : dsnv) {
                    out.writeObject(nhanVien);
            }
            out.flush();
            out.close();
        }catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("Ghi thanh cong");
    }
    public void docFile() {
        dsnv = new ArrayList<THI_MORONG>();
        try {
            FileInputStream fin = new FileInputStream("NhanVien.dat");
            ObjectInputStream oin = new ObjectInputStream(fin);
            THI_MORONG nv;
            while((nv = (THI_MORONG)oin.readObject()) != null) {
                dsnv.add(nv);
            }
            oin.close();
        } catch (EOFException e) {
        System.out.println("Da doc het file");
        } catch (FileNotFoundException e) {
            System.err.println("Khong tim thay file");
        } catch (IOException e) {
            System.err.println("Loi doc file");
        } catch (ClassNotFoundException e) {
            System.err.println("Loi dinh dang file");
        }
    }
}
