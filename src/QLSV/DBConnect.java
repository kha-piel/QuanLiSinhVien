package QLSV;

import javax.swing.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;



class DBConnect {


    public static Connection Ketnoi(){
        Connection conn = null;

        // Thông tin kết nối
        String url = "jdbc:mysql://localhost:3306/quanlisinhvien?useUnicode=true&characterEncoding=UTF-8";
        String username = "root";
        String pass = "Kha180407@";



        try{

            conn = DriverManager.getConnection(url, username, pass);

            JOptionPane.showMessageDialog(null, "Kết nối CSDL thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            return conn;

        } catch (SQLException e) {

            String errorMessage = "Kết nối CSDL thất bại! Vui lòng kiểm tra dịch vụ MySQL và thông tin đăng nhập.\nChi tiết lỗi: " + e.getMessage();
            JOptionPane.showMessageDialog(null, errorMessage, "Lỗi Kết nối", JOptionPane.ERROR_MESSAGE);

            return null;
        }
    }
}