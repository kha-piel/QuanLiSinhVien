package QLSV;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Vector;
import java.util.Date;
import java.awt.geom.RoundRectangle2D;
import javax.swing.border.AbstractBorder;

import com.toedter.calendar.JDateChooser;

public class frmQuanLySinhVien {
    JFrame frmMain;


    JTextField txtMaSV, txtHo, txtTen, txtDiaChi, txtSĐT, txtMaLop;
    JDateChooser txtngaysinh;
    JRadioButton Nam, Nu;
    JLabel anh;
    JButton btnBrown, btnThem, btnSua, btnXoa, btnLuu, btnReload, btnTroVe;
    JTable table;
    String filename;
    Connection conn;
    PreparedStatement stmt;
    ResultSet rs;
    Vector Col;
    boolean isInsert, isUpdate;


    private final Font LABEL_FONT = new Font("SansSerif", Font.BOLD, 14);
    private final Font INPUT_FONT = new Font("SansSerif", Font.PLAIN, 14);
    private final Font BUTTON_FONT = new Font("SansSerif", Font.BOLD, 14);


    private final int INPUT_CORNER_RADIUS = 10;
    private final Color INPUT_BORDER_COLOR = new Color(28, 28, 28);


    public frmQuanLySinhVien(Connection externalConn) {
        this.conn = externalConn;


        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        double width = screenSize.getWidth();
        double height = screenSize.getHeight();

        Color customGrayBackground = new Color(255, 255, 255);
        RoundedBorder roundedBorder = new RoundedBorder(INPUT_CORNER_RADIUS, INPUT_BORDER_COLOR, 1);


        frmMain = new JFrame("Quản lý sinh viên");
        frmMain.setBounds((int) width / 2 - 500, (int) height / 2 - 400, 1000, 800);
        frmMain.setLayout(new BorderLayout());
        frmMain.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frmMain.getContentPane().setBackground(customGrayBackground);


        JPanel panel1 = new JPanel();
        panel1.setBackground(Color.WHITE);

        JLabel lblID = new JLabel("Mã SV:");
        lblID.setFont(LABEL_FONT);
        txtMaSV = new JTextField(10);
        txtMaSV.setFont(INPUT_FONT);
        txtMaSV.setBackground(Color.WHITE);
        txtMaSV.setBorder(roundedBorder);

        JLabel lblMaLop = new JLabel("Mã Lớp:");
        lblMaLop.setFont(LABEL_FONT);
        txtMaLop = new JTextField(10);
        txtMaLop.setFont(INPUT_FONT);
        txtMaLop.setBackground(Color.WHITE);
        txtMaLop.setBorder(roundedBorder);

        JLabel lblHo = new JLabel("Họ:");
        lblHo.setFont(LABEL_FONT);
        txtHo = new JTextField(15);
        txtHo.setFont(INPUT_FONT);
        txtHo.setBackground(Color.WHITE);
        txtHo.setBorder(roundedBorder);

        JLabel lblTen = new JLabel("Tên:");
        lblTen.setFont(LABEL_FONT);
        txtTen = new JTextField(15);
        txtTen.setFont(INPUT_FONT);
        txtTen.setBackground(Color.WHITE);
        txtTen.setBorder(roundedBorder);

        JLabel lblSĐT = new JLabel("Số ĐT:");
        lblSĐT.setFont(LABEL_FONT);
        txtSĐT = new JTextField(15);
        txtSĐT.setFont(INPUT_FONT);
        txtSĐT.setBackground(Color.WHITE);
        txtSĐT.setBorder(roundedBorder);

        JLabel lblGioiTinh = new JLabel("Giới tính: ");
        lblGioiTinh.setFont(LABEL_FONT);


        Nam = new JRadioButton("Nam");
        Nu = new JRadioButton("Nữ");
        Nam.setBackground(Color.WHITE);
        Nu.setBackground(Color.WHITE);

        Nam.setFocusPainted(false);
        Nu.setFocusPainted(false);

        ButtonGroup GioiTinh = new ButtonGroup();
        GioiTinh.add(Nam);
        GioiTinh.add(Nu);

        JPanel PanelGioiTinh = new JPanel();
        PanelGioiTinh.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 0));
        PanelGioiTinh.add(Nam);
        PanelGioiTinh.add(Nu);
        PanelGioiTinh.setBackground(Color.WHITE);

        JLabel lblngaysinh = new JLabel("Ngày Sinh:");
        lblngaysinh.setFont(LABEL_FONT);
        txtngaysinh = new JDateChooser();
        txtngaysinh.setFont(INPUT_FONT);

        try {
            JTextField dateEditor = (JTextField) txtngaysinh.getDateEditor().getUiComponent();
            dateEditor.setBorder(roundedBorder);
            dateEditor.setBackground(Color.WHITE);
            txtngaysinh.setOpaque(false);
            txtngaysinh.getJCalendar().setBackground(Color.WHITE);
            txtngaysinh.setBackground(Color.WHITE);
        } catch (Exception e) {

        }


        JLabel lblDiaChi = new JLabel("Địa Chỉ:");
        lblDiaChi.setFont(LABEL_FONT);
        txtDiaChi = new JTextField(15);
        txtDiaChi.setFont(INPUT_FONT);
        txtDiaChi.setBackground(Color.WHITE);
        txtDiaChi.setBorder(roundedBorder);


        Component filler1 = Box.createHorizontalStrut(20);
        Component filler2 = Box.createHorizontalStrut(20);

        GroupLayout layout = new GroupLayout(panel1);
        panel1.setLayout(layout);

        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);


        layout.setHorizontalGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(lblID)
                        .addComponent(lblHo)
                        .addComponent(lblSĐT)
                        .addComponent(lblngaysinh)
                )
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(txtMaSV, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE, Short.MAX_VALUE)
                        .addComponent(txtHo, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE, Short.MAX_VALUE)
                        .addComponent(txtSĐT, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE, Short.MAX_VALUE)
                        .addComponent(txtngaysinh, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE, Short.MAX_VALUE)
                )
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(lblMaLop)
                        .addComponent(lblTen)
                        .addComponent(lblGioiTinh)
                        .addComponent(lblDiaChi)
                )
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(txtMaLop, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE, Short.MAX_VALUE)
                        .addComponent(txtTen, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE, Short.MAX_VALUE)
                        .addComponent(PanelGioiTinh, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE, Short.MAX_VALUE)
                        .addComponent(txtDiaChi, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE, Short.MAX_VALUE)
                )
        );

        layout.setVerticalGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(lblID)
                        .addComponent(txtMaSV)
                        .addComponent(lblMaLop)
                        .addComponent(txtMaLop)
                )
                .addGap(5)

                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(lblHo)
                        .addComponent(txtHo)
                        .addComponent(lblTen)
                        .addComponent(txtTen))
                .addGap(5)

                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(lblSĐT)
                        .addComponent(txtSĐT)
                        .addComponent(lblGioiTinh)
                        .addComponent(PanelGioiTinh))
                .addGap(5)

                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(lblngaysinh)
                        .addComponent(txtngaysinh)
                        .addComponent(lblDiaChi)
                        .addComponent(txtDiaChi))
        );


        panel1.setPreferredSize(new Dimension(550, 160));

        JPanel panel2 = new JPanel(new BorderLayout());
        anh = new JLabel();
        anh.setBorder(new TitledBorder(null, "Hình"));
        panel2.setBackground(Color.WHITE);

        btnBrown = new RoundedButton("Chọn Hình", 15);
        btnBrown.setBackground(new Color(200, 200, 200));
        btnBrown.setForeground(Color.BLACK);
        btnBrown.setFont(BUTTON_FONT);
        btnBrown.setFocusPainted(false);

        panel2.add(anh, BorderLayout.CENTER);
        panel2.add(btnBrown, BorderLayout.SOUTH);
        panel2.setPreferredSize(new Dimension(200, 200));

        JPanel totalPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        totalPanel.add(panel1);
        totalPanel.add(panel2);
        totalPanel.setBackground(customGrayBackground);

        frmMain.add(totalPanel, BorderLayout.NORTH);

        table = new JTable();
        table.setFont(INPUT_FONT);
        JScrollPane scrollPane = new JScrollPane(table);
        frmMain.add(scrollPane, BorderLayout.CENTER);

        int largerCornerRadius = 30;

        btnThem = new RoundedButton("Thêm", largerCornerRadius);
        btnThem.setPreferredSize(new Dimension(90, 45));
        btnSua = new RoundedButton("Sửa", largerCornerRadius);
        btnSua.setPreferredSize(new Dimension(90, 45));
        btnXoa = new RoundedButton("Xóa", largerCornerRadius);
        btnXoa.setPreferredSize(new Dimension(90, 45));
        btnLuu = new RoundedButton("Lưu", largerCornerRadius);
        btnLuu.setPreferredSize(new Dimension(90, 45));
        btnReload = new RoundedButton("Reload", largerCornerRadius);
        btnReload.setPreferredSize(new Dimension(100, 45));
        btnTroVe = new RoundedButton("Trở về", largerCornerRadius);
        btnTroVe.setPreferredSize(new Dimension(90, 45));

        btnThem.setFont(BUTTON_FONT); btnThem.setBackground(new Color(0, 123, 255)); btnThem.setForeground(Color.WHITE); btnThem.setFocusPainted(false);
        btnSua.setFont(BUTTON_FONT); btnSua.setBackground(new Color(255, 193, 7)); btnSua.setForeground(Color.BLACK); btnSua.setFocusPainted(false);
        btnXoa.setFont(BUTTON_FONT); btnXoa.setBackground(new Color(220, 53, 69)); btnXoa.setForeground(Color.WHITE); btnXoa.setFocusPainted(false);
        btnLuu.setFont(BUTTON_FONT); btnLuu.setBackground(new Color(40, 167, 69)); btnLuu.setForeground(Color.WHITE); btnLuu.setFocusPainted(false);
        btnReload.setFont(BUTTON_FONT); btnReload.setBackground(new Color(108, 117, 125)); btnReload.setForeground(Color.WHITE); btnReload.setFocusPainted(false);
        btnTroVe.setFont(BUTTON_FONT); btnTroVe.setBackground(new Color(230, 230, 230)); btnTroVe.setForeground(Color.BLACK); btnTroVe.setFocusPainted(false);


        JPanel SouthPanel = new JPanel(new FlowLayout());
        SouthPanel.add(btnThem);
        SouthPanel.add(btnSua);
        SouthPanel.add(btnXoa);
        SouthPanel.add(btnLuu);
        SouthPanel.add(btnReload);
        SouthPanel.add(btnTroVe);
        SouthPanel.setBackground(customGrayBackground);

        frmMain.add(SouthPanel, BorderLayout.SOUTH);

        Col = new Vector();
        Col.addElement("Mã SV");
        Col.addElement("Mã Lớp");
        Col.addElement("Họ");
        Col.addElement("Tên");
        Col.addElement("SĐT");
        Col.addElement("Giới tính");
        Col.addElement("Ngày Sinh");
        Col.addElement("Địa chỉ");
        Col.addElement("Hình");



        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (conn == null) return;

                int row = table.getSelectedRow();
                txtMaSV.setText(table.getValueAt(row, 0).toString());
                txtMaLop.setText(table.getValueAt(row, 1).toString());
                txtHo.setText(table.getValueAt(row, 2).toString());
                txtTen.setText(table.getValueAt(row, 3).toString());
                txtSĐT.setText(table.getValueAt(row, 4).toString());

                if (table.getValueAt(row, 5).toString().equals("Nam"))
                    Nam.setSelected(true);
                else
                    Nu.setSelected(true);

                String dateOuput = table.getValueAt(row, 6).toString();
                try {
                    SimpleDateFormat dbFormat = new SimpleDateFormat("yyyy-MM-dd");
                    Date date = dbFormat.parse(dateOuput);
                    txtngaysinh.setDate(date);
                } catch (ParseException e1) {
                    e1.printStackTrace();
                }

                txtDiaChi.setText(table.getValueAt(row, 7).toString());

                String sql = "Select anh from SinhVien where MaSV=?";
                try {
                    stmt = conn.prepareStatement(sql);
                    stmt.setInt(1, Integer.parseInt(txtMaSV.getText()));
                    rs = stmt.executeQuery();
                    if (rs.next()) {
                        byte[] bytes = rs.getBytes("anh");
                        if (bytes != null) {
                            ImageIcon icon = new ImageIcon(new ImageIcon(bytes).getImage().getScaledInstance(anh.getWidth(), anh.getHeight() - 15, Image.SCALE_SMOOTH));
                            anh.setIcon(icon);
                        } else {
                            anh.setIcon(null);
                        }
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        btnBrown.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser fileChooser = new JFileChooser();
                FileNameExtensionFilter filter = new FileNameExtensionFilter("Images", "jpg", "png");
                fileChooser.setFileFilter(filter);
                int i = fileChooser.showOpenDialog(frmMain);
                if (i == JFileChooser.APPROVE_OPTION) {
                    File file = fileChooser.getSelectedFile();
                    filename = file.getAbsolutePath();
                    try {
                        BufferedImage bi = ImageIO.read(file);
                        ImageIcon icon = new ImageIcon(new ImageIcon(bi).getImage().getScaledInstance(anh.getWidth(), anh.getHeight() - 15, Image.SCALE_SMOOTH));
                        anh.setIcon(icon);
                    } catch (IOException e1) {
                        e1.printStackTrace();
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
            }
        });

        btnThem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtMaSV.setEnabled(true);
                txtMaLop.setEnabled(true);
                txtHo.setEnabled(true);
                txtTen.setEnabled(true);
                txtngaysinh.setEnabled(true);
                txtDiaChi.setEnabled(true);
                txtSĐT.setEnabled(true);
                btnBrown.setEnabled(true);
                btnThem.setEnabled(false);
                btnSua.setEnabled(false);
                btnLuu.setEnabled(true);
                isInsert = true;
                isUpdate = false;
                txtMaSV.setText("");
                txtMaLop.setText("");
                txtHo.setText("");
                txtTen.setText("");
                txtDiaChi.setText("");
                txtSĐT.setText("");
                txtngaysinh.setDate(null);
                Nam.setSelected(true);
                anh.setIcon(null);
                filename = null;
            }
        });

        btnSua.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!txtMaSV.getText().equals("")) {
                    txtMaSV.setEnabled(false);
                    txtMaLop.setEnabled(true);
                    txtHo.setEnabled(true);
                    txtTen.setEnabled(true);
                    txtngaysinh.setEnabled(true);
                    txtDiaChi.setEnabled(true);
                    txtSĐT.setEnabled(true);
                    btnBrown.setEnabled(true);
                    btnThem.setEnabled(false);
                    btnSua.setEnabled(false);
                    btnLuu.setEnabled(true);
                    isInsert = false;
                    isUpdate = true;
                }
            }
        });

        btnLuu.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (conn == null) {
                    JOptionPane.showMessageDialog(frmMain, "Lỗi: Không có kết nối CSDL!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (isInsert) {
                    String sql = "INSERT INTO SinhVien (MaSV, MaLop, Ho, Ten, SĐT, GioiTinh, ngaysinh, DiaChi, Anh) VALUES(?,?,?,?,?,?,?,?,?)";
                    try {
                        stmt = conn.prepareStatement(sql);
                        stmt.setInt(1, Integer.parseInt(txtMaSV.getText()));
                        stmt.setString(2, txtMaLop.getText());
                        stmt.setString(3, txtHo.getText());
                        stmt.setString(4, txtTen.getText());
                        stmt.setString(5, txtSĐT.getText());

                        if (Nam.isSelected())
                            stmt.setString(6, "Nam");
                        else
                            stmt.setString(6, "Nữ");

                        Date date = txtngaysinh.getDate();
                        String DateInput = new SimpleDateFormat("yyyy-MM-dd").format(date);
                        stmt.setString(7, DateInput);
                        stmt.setString(8, txtDiaChi.getText());

                        if (filename != null) {
                            File imgFile = new File(filename);
                            FileInputStream fis = new FileInputStream(imgFile);
                            stmt.setBinaryStream(9, fis, imgFile.length());
                        } else {
                            stmt.setNull(9, Types.BLOB);
                        }

                        stmt.executeUpdate();
                        JOptionPane.showMessageDialog(frmMain, "Thêm hồ sơ thành công", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                        LoadData();
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(frmMain, "Lỗi thêm hồ sơ: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
                        System.out.println(ex.getMessage());
                    }
                }

                if (isUpdate) {
                    String sql = "UPDATE SinhVien SET MaLop=?, Ho=?, Ten=?, SĐT=?, GioiTinh=?, ngaysinh=?, DiaChi=? WHERE MaSV=?";
                    try {
                        stmt = conn.prepareStatement(sql);
                        stmt.setString(1, txtMaLop.getText());
                        stmt.setString(2, txtHo.getText());
                        stmt.setString(3, txtTen.getText());
                        stmt.setString(4, txtSĐT.getText());

                        if (Nam.isSelected())
                            stmt.setString(5, "Nam");
                        else
                            stmt.setString(5, "Nữ");

                        Date date = txtngaysinh.getDate();
                        String DateInput = new SimpleDateFormat("yyyy-MM-dd").format(date);
                        stmt.setString(6, DateInput); // ngaysinh
                        stmt.setString(7, txtDiaChi.getText());
                        stmt.setInt(8, Integer.parseInt(txtMaSV.getText()));
                        stmt.executeUpdate();

                        if (filename != null) {
                            String sql1 = "UPDATE SinhVien SET Anh=? WHERE MaSV=?";
                            stmt = conn.prepareStatement(sql1);
                            File imgFile = new File(filename);
                            FileInputStream fis = new FileInputStream(imgFile);
                            stmt.setBinaryStream(1, fis, imgFile.length());
                            stmt.setInt(2, Integer.parseInt(txtMaSV.getText()));
                            stmt.executeUpdate();
                        }

                        JOptionPane.showMessageDialog(frmMain, "Sửa thành công", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                        LoadData();
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(frmMain, "Lỗi sửa hồ sơ: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
                        System.out.println(ex.getMessage());
                    }
                }
            }
        });

        btnXoa.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (conn == null) {
                    JOptionPane.showMessageDialog(frmMain, "Lỗi: Không có kết nối CSDL!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                int row = table.getSelectedRow();
                if(row == -1) {
                    JOptionPane.showMessageDialog(frmMain, "Vui lòng chọn một dòng để xóa.", "Thông báo", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int MaSV = Integer.parseInt(table.getValueAt(row, 0).toString());
                int i = JOptionPane.showConfirmDialog(frmMain, "Bạn có chắc chắn muốn xóa hồ sơ này không?", "Xóa hồ sơ", JOptionPane.YES_NO_OPTION);
                if (i == JOptionPane.YES_OPTION) {
                    // Sử dụng MaSV
                    String sql = "DELETE FROM SinhVien WHERE MaSV=?";
                    try {
                        stmt = conn.prepareStatement(sql);
                        stmt.setInt(1, MaSV);
                        stmt.executeUpdate();
                        JOptionPane.showMessageDialog(frmMain, "Thông tin đã xóa", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                        LoadData();
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(frmMain, "Lỗi xóa hồ sơ: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
                        System.out.println(ex.getMessage());
                    }
                }
            }
        });

        btnReload.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                LoadData();
            }
        });

        btnTroVe.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frmMain.dispose();
                if (conn != null) {
                    new formDN(conn);
                }
            }
        });

        frmMain.setVisible(true);
        LoadData();
    }

    void LoadData() {
        if (conn == null) {
            System.out.println("Không thể tải dữ liệu: Kết nối CSDL bị null.");
            return;
        }

        txtMaSV.setEnabled(false);
        txtMaLop.setEnabled(false);
        txtHo.setEnabled(false);
        txtTen.setEnabled(false);
        txtDiaChi.setEnabled(false);
        txtSĐT.setEnabled(false);
        txtngaysinh.setEnabled(false);
        btnBrown.setEnabled(false);
        btnLuu.setEnabled(false);

        btnThem.setEnabled(true);
        btnSua.setEnabled(true);
        btnXoa.setEnabled(true);

        isInsert = false;
        isUpdate = false;
        filename = null;
        anh.setIcon(null);
        txtMaSV.setText("");
        txtMaLop.setText("");
        txtHo.setText("");
        txtTen.setText("");
        txtDiaChi.setText("");
        txtSĐT.setText("");
        txtngaysinh.setDate(null);
        Nam.setSelected(true);


        String sql = "SELECT MaSV, MaLop, Ho, Ten, SĐT, GioiTinh, ngaysinh, DiaChi, Anh FROM SinhVien";
        try {

            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();
            Vector Data = new Vector();
            while (rs.next()) {
                Vector sinhvien = new Vector();
                sinhvien.addElement(rs.getInt("MaSV"));
                sinhvien.addElement(rs.getString("MaLop"));
                sinhvien.addElement(rs.getString("Ho"));
                sinhvien.addElement(rs.getString("Ten"));
                sinhvien.addElement(rs.getString("SĐT"));
                sinhvien.addElement(rs.getString("GioiTinh"));
                sinhvien.addElement(rs.getString("ngaysinh"));
                sinhvien.addElement(rs.getString("DiaChi"));
                sinhvien.addElement(rs.getString("Anh"));
                Data.addElement(sinhvien);
            }
            table.setModel(new DefaultTableModel(Data, Col));
        } catch (Exception e) {
            System.out.println(e.getMessage());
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
            int padding = radius / 2 + thickness + 1;
            return new Insets(padding, padding, padding, padding);
        }

        @Override
        public Insets getBorderInsets(Component c, Insets insets) {
            int padding = radius / 2 + thickness + 1;
            insets.left = insets.right = insets.bottom = insets.top = padding;
            return insets;
        }
    }



    public class RoundedButton extends JButton {

        private int cornerRadius = 25;

        public RoundedButton(String text) {
            super(text);
            setContentAreaFilled(false);
            setBorder(new EmptyBorder(10, 20, 10, 20));
            setFocusPainted(false);
        }

        public RoundedButton(String text, int radius) {
            super(text);
            this.cornerRadius = radius;
            setContentAreaFilled(false);
            setBorder(new EmptyBorder(5, 10, 5, 10));
            setFocusPainted(false);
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
}