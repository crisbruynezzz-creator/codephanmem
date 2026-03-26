package Gui_Nhan_File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class main {
    public static void main(String[] args) {
        String url = "jdbc:sqlserver://localhost:1433;databaseName=FileTransferDB;encrypt=false";
        String user = "sa";
        String pass = "vxha15052006";

        try (Connection conn = DriverManager.getConnection(url, user, pass)) {
            JOptionPane.showMessageDialog(null, "Kết nối SQL Server thành công!");

            // Mở ServerFrame trước
          java.awt.EventQueue.invokeLater(() -> {
                new Server().setVisible(true);
            });

          java.awt.EventQueue.invokeLater(() -> {
                new Client().setVisible(true);
            });

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Không thể kết nối SQL Server!\n" + e.getMessage());
            System.exit(0);
        }
    }
}
