// Trong file main.java
package QLSV;

import javax.swing.SwingUtilities;
import javax.swing.UIManager; // Cần import UIManager
import java.sql.Connection;

public class main {
    static DBConnect connect_db = new DBConnect();

    public static void main(String[] args) {


        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {

        }


        Connection conn = null;
        try {
            conn = connect_db.Ketnoi();
        } catch (RuntimeException e) {
            System.err.println("Lỗi nghiêm trọng: Không thể kết nối CSDL.");
            return;
        }

        final Connection finalConn = conn;

        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new formDN(finalConn);
            }
        });
    }
}