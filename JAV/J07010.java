import java.io.*;
import java.util.*;

public class jav{
    public static class J07010{
        String maSV;
        String hoTen;
        String maLop;
        String ngaySinh;
        double GPA;
        public SinhVien(int index,String ten,String lop,String ngay,double gpa){
            this.maSV=String.format("B20DCCN%03d",index);
            this.hoTen=ten;
            this.maLop=lop;
            this.ngaySinh=ngay;
            this.GPA=gpa;
            this.chuanhoa();
        }
        public void chuanhoa(){
            //ngaysinh
            if(this.ngaySinh.charAt(2)!='/') this.ngaySinh="0"+this.ngaySinh;
            if(this.ngaySinh.charAt(5)!='/') this.ngaySinh=ngaySinh.substring(0,3)+"0"+ngaySinh.substring(3);
        }
        public void in(){
            System.out.printf("%s %s %s %s %.2f\n",maSV,hoTen,maLop,ngaySinh,GPA);
        }
    }
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Scanner sc=new Scanner(new File("SV.in"));
        //Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        for(int i=1;i<=t;i++){
            sc.nextLine();
            SinhVien a=new SinhVien(i,sc.nextLine(),sc.next(),sc.next(),sc.nextDouble());
            a.in();
        }

    }
}
