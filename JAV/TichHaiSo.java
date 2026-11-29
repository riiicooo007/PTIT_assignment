import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TichHaiSo extends JFrame implements ActionListener {
    JTextField term1;
    JTextField term2;

    JButton cong;
    JButton tru;
    JButton nhan;
    JButton chia;

    JLabel kQua;

    JButton bthoat;

    double a,b;
    double result;


    public TichHaiSo(){
        this.setLayout(new GridLayout(4,0));

        //khai báo các Panel
        JPanel nhap=new JPanel(new GridLayout(0,2,5,5));
        JPanel toanTu=new JPanel(new GridLayout(1,4,10,10));
        JPanel ketQua=new JPanel(new GridLayout(1,2));
        JPanel thoat=new JPanel(new GridLayout(1,1));

        //chèn phần tử vào Panel nhập dữ liệu
        JLabel text1 = new JLabel("Nhập vào đây số thứ nhất: ");
        JLabel text2 = new JLabel("Nhập vào đây số thứ hai: ");
        term1=new JTextField();
        term2=new JTextField();
        nhap.add(text1);
        nhap.add(term1);
        nhap.add(text2);
        nhap.add(term2);

        //chèn phần tử vào Panel toán tử
        cong=new JButton("+");
        tru=new JButton("-");
        nhan=new JButton("*");
        chia=new JButton("/");
        toanTu.add(cong);
        toanTu.add(tru);
        toanTu.add(nhan);
        toanTu.add(chia);

        //chèn các phần tử vào Panel kết quả
        kQua=new JLabel("Kết quả là: ");
        ketQua.add(kQua);

        //chèn các phần tử vào Panel thoát
        bthoat=new JButton("Ấn vào đây để... xem thêm");
        thoat.add(bthoat);

        //chèn vào Frame chính
        this.add(nhap);
        this.add(toanTu);
        this.add(ketQua);
        this.add(thoat);

        //bắt đầu tính toán
        this.add();

        this.init();
    }

    public void init(){
        this.setSize(350,350);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setVisible(true);
    }

    public void add(){
        term1.addActionListener(this);
        term2.addActionListener(this);
        cong.addActionListener(this);
        tru.addActionListener(this);
        nhan.addActionListener(this);
        chia.addActionListener(this);
        //kQua.addActionListener(this);
        bthoat.addActionListener(this);
    }

    public static void main(String[] args) {
        new TichHaiSo();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String s=""+e.getActionCommand();
        System.out.println("Log: Vừa bấm ("+s+") rồi đấy");

        if(e.getSource()==bthoat){
            System.exit(0);
        }
        if(s.equals("+")||s.equals("-")||s.equals("*")||s.equals("/"))
            tinhtoan(s);
    }
    public void tinhtoan(String s){
        String aa=term1.getText().trim();
        String bb=term2.getText().trim();
        if(aa.isEmpty() || bb.isEmpty()){
            kQua.setText("Nhập số đi đã?");
            return;
        }

        try {
            a=Double.parseDouble(aa);
            b=Double.parseDouble(bb);
        }
        catch(NumberFormatException ex){
            kQua.setText("Nhập dạng số cơ mà");
            return;
        }
        if(s.equals("+")) kQua.setText("Ra "+(a+b)+" nha");
        if(s.equals("-")) kQua.setText("Ra "+(a-b)+" nha");
        if(s.equals("*")) kQua.setText("Ra "+(a*b)+" nha");
        if(s.equals("/")){
            if(b==0.0){
                kQua.setText("Mẫu bằng 0 thì chia kiểu gì");
                return;
            }
            else
                kQua.setText("Ra "+(a/b)+" nha");
        }
    }

}
