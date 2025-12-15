package QLSV;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.border.AbstractBorder;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.geom.RoundRectangle2D;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class formDN {

    JFrame main;
    JTextField txtUser;
    JPasswordField txtPass;
    JButton btnLogin, btnLogout, btnTogglePass;
    boolean isPasswordVisible = false;

    Connection conn;
    PreparedStatement stmt;
    ResultSet rs;
    JLabel lblUser, lblPass;

    private final int INPUT_HEIGHT = 30;
    private final char DEFAULT_ECHO_CHAR = '*';

    public formDN(Connection externalConn){
        this.conn = externalConn;

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        double width = screenSize.getWidth();
        double height = screenSize.getHeight();

        main = new JFrame("Đăng Nhập");
        main.setBounds((int) width/2-250,(int)height/2-200,500,400);
        main.setResizable(false);
        main.setLayout(null);
        main.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        Color lightGray = new Color(255, 255, 255);
        main.getContentPane().setBackground(lightGray);

        JLabel labelTitle = new JLabel("Quản Lý Sinh Viên");
        labelTitle.setFont(new Font("Courier New",Font.BOLD,25));
        labelTitle.setBounds(130,20,400,50);
        main.add(labelTitle);


        JPanel panel = new JPanel();
        panel.setBounds(50,100,400,170);
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        int cornerRadius = 15;
        Color borderColor = new Color(54, 53, 53);
        int borderThickness = 1;
        RoundedBorder roundedBorder = new RoundedBorder(cornerRadius, borderColor, borderThickness);

        Font inputFont = new Font("SansSerif", Font.PLAIN, 14);


        lblUser = new JLabel("Tên người dùng:");
        lblUser.setBounds(5,40,150,INPUT_HEIGHT);

        lblPass = new JLabel("Mật khẩu:");
        lblPass.setBounds(50,40 + INPUT_HEIGHT + 10,150,INPUT_HEIGHT);

        lblUser.setFont(inputFont);
        lblPass.setFont(inputFont);


        txtUser = new JTextField();
        txtUser.setBounds(120,40,240,INPUT_HEIGHT);
        txtUser.setFont(inputFont);
        txtUser.setBorder(roundedBorder);

        txtPass = new JPasswordField();
        txtPass.setBounds(120,40 + INPUT_HEIGHT + 10,200,INPUT_HEIGHT);
        txtPass.setFont(inputFont);
        txtPass.setBorder(roundedBorder);
        txtPass.setEchoChar(DEFAULT_ECHO_CHAR);


        btnTogglePass = new RoundedButton("👁", cornerRadius);
        btnTogglePass.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnTogglePass.setBounds(330, 40 + INPUT_HEIGHT + 10, 30, INPUT_HEIGHT);
        btnTogglePass.setBackground(new Color(230, 230, 230));
        btnTogglePass.setForeground(Color.BLACK);

        btnTogglePass.addActionListener(e -> {
            isPasswordVisible = !isPasswordVisible;
            if (isPasswordVisible) {
                txtPass.setEchoChar((char) 0);
                btnTogglePass.setText("🔒");
            } else {
                txtPass.setEchoChar(DEFAULT_ECHO_CHAR);
                btnTogglePass.setText("👁");
            }
        });


        panel.add(lblUser);
        panel.add(lblPass);
        panel.add(txtUser);
        panel.add(txtPass);
        panel.add(btnTogglePass);
        main.add(panel);


        TitledBorder titledBorder = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(63, 63, 63), 2),
                "Đăng Nhập Hệ Thống"
        );
        titledBorder.setTitleFont(new Font("Sans-serif ", Font.BOLD, 14));
        titledBorder.setTitleColor(new Color(72, 72, 72));
        panel.setBorder(titledBorder);


        btnLogin = new RoundedButton("Login");
        btnLogout = new RoundedButton("Logout");

        Font buttonFont = new Font("SansSerif", Font.BOLD, 16);
        btnLogin.setFont(buttonFont);
        btnLogout.setFont(buttonFont);

        btnLogin.setBackground(new Color(0, 123, 255));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);

        btnLogout.setBackground(new Color(220, 53, 69));
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setFocusPainted(false);

        btnLogin.setBounds(80, 290, 120, 60);
        btnLogout.setBounds(280, 290, 120, 60);

        btnLogin.addActionListener(e -> {
            Login();
        });
        btnLogout.addActionListener(e -> {
            main.dispose();
        });
        main.add(btnLogin);
        main.add(btnLogout);


        txtPass.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e){
                if(e.getKeyCode()==KeyEvent.VK_ENTER){
                    Login();
                }
            }
        });

        main.setVisible(true);
    }


    void Login(){
        String sql = "SELECT * FROM quanlisinhvien.taikhoan WHERE TRIM(Ten)=? AND TRIM(MatKhau)=?";

        char[] passwordChars = txtPass.getPassword();
        String password = new String(passwordChars).trim();

        String username = txtUser.getText().trim();

        if (conn == null) {
            JOptionPane.showMessageDialog(null,"Lỗi: Không có kết nối CSDL!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try{
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, password);

            rs = stmt.executeQuery();

            if(rs.next()){
                JOptionPane.showMessageDialog(null,"Đăng Nhập Thành Công", "Thông Báo", JOptionPane.INFORMATION_MESSAGE);

                main.dispose();

                new frmQuanLySinhVien(this.conn);

            } else {

                JOptionPane.showMessageDialog(null,"Không Có Tài Khoản Hợp Lệ", "Thông Báo", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch(Exception e){
            e.printStackTrace();
            JOptionPane.showMessageDialog(null,"Lỗi Đăng Nhập Hoặc Truy Vấn Dữ Liệu: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        } finally {

            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }


    public class RoundedButton extends JButton {

        private int cornerRadius = 25;

        public RoundedButton(String text) {
            super(text);
            setContentAreaFilled(false);
            setBorder(new EmptyBorder(10, 20, 10, 20));
        }

            public RoundedButton(String text, int radius) {
            super(text);
            this.cornerRadius = radius;
            setContentAreaFilled(false);
            setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            Color buttonColor = getBackground();
            if (getModel().isArmed()) {
                buttonColor = buttonColor.darker();
            }

            g2.setColor(buttonColor);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, cornerRadius, cornerRadius);

            super.paintComponent(g2);
            g2.dispose();
        }
    }

    class RoundedBorder extends AbstractBorder {
        private int radius;
        private Color color;
        private int thickness;

        RoundedBorder(int radius, Color color, int thickness) {
            this.radius = radius;
            this.color = color;
            this.thickness = thickness;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(color);
            g2.setStroke(new BasicStroke(thickness));

            g2.draw(new RoundRectangle2D.Double(
                    x + thickness / 2.0,
                    y + thickness / 2.0,
                    width - thickness,
                    height - thickness,
                    radius,
                    radius
            ));
            g2.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            int horizontalPadding = radius + thickness;
            int verticalPadding = 5;

            return new Insets(verticalPadding, horizontalPadding, verticalPadding, horizontalPadding);
        }

        @Override
        public Insets getBorderInsets(Component c, Insets insets) {
            int horizontalPadding = radius + thickness;
            int verticalPadding = 5;

            insets.top = verticalPadding;
            insets.bottom = verticalPadding;
            insets.left = horizontalPadding;
            insets.right = horizontalPadding;
            return insets;
        }
    }

}