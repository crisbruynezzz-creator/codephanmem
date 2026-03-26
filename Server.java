package Gui_Nhan_File;
import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.ResultSet;
import java.sql.SQLException;



public class Server extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Server.class.getName());
    public Server() {
        initComponents();
        loadAllHistory();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblServerFiles = new javax.swing.JTable();
        lblStatus = new javax.swing.JLabel();
        btThoat = new javax.swing.JButton();
        btNhan = new javax.swing.JButton();
        btSua = new javax.swing.JButton();
        btXoa = new javax.swing.JButton();
        txtSearch = new javax.swing.JTextField();
        btSearch = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblTitle.setBackground(new java.awt.Color(51, 255, 0));
        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitle.setText("Phần mềm nhận file –  Server");
        lblTitle.setToolTipText("");
        lblTitle.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        lblTitle.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        tblServerFiles.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "Tên File", "Người gửi", "Thời gian"
            }
        ));
        jScrollPane1.setViewportView(tblServerFiles);

        lblStatus.setText("Trạng thái:");

        btThoat.setBackground(new java.awt.Color(204, 204, 204));
        btThoat.setText("Thoát");
        btThoat.addActionListener(this::btThoatActionPerformed);

        btNhan.setBackground(new java.awt.Color(0, 255, 0));
        btNhan.setText("Nhận file");
        btNhan.addActionListener(this::btNhanActionPerformed);

        btSua.setBackground(new java.awt.Color(0, 255, 204));
        btSua.setText("Sửa");
        btSua.addActionListener(this::btSuaActionPerformed);

        btXoa.setBackground(new java.awt.Color(255, 153, 0));
        btXoa.setText("Xóa");
        btXoa.addActionListener(this::btXoaActionPerformed);

        btSearch.setBackground(new java.awt.Color(255, 255, 0));
        btSearch.setText("Tìm kiếm");
        btSearch.addActionListener(this::btSearchActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 452, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btNhan, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                            .addComponent(btSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                            .addComponent(btXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btThoat, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btSua, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 440, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addComponent(lblTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 283, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btNhan, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btSua, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btThoat, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btSearch, javax.swing.GroupLayout.DEFAULT_SIZE, 63, Short.MAX_VALUE)
                    .addComponent(txtSearch))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    private boolean isListening = false;
    
    private void btNhanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btNhanActionPerformed

    if (isListening) {
        JOptionPane.showMessageDialog(this, "Đã đang lắng nghe rồi!");
        return;
    }

    isListening = true;
    lblStatus.setText("Trạng thái: Đang lắng nghe...");

    new Thread(() -> {
        ServerSocket server = null;
        try {
            server = new ServerSocket(8888);
            Socket socket = server.accept();

            // Nhận tên file từ Client
            DataInputStream dis = new DataInputStream(socket.getInputStream());
            String fileName = dis.readUTF();

            // Tạo thư mục lưu file
            File dir = new File("D:\\Received");
            if (!dir.exists()) dir.mkdirs();

            File outputFile = new File(dir, fileName);
            FileOutputStream fos = new FileOutputStream(outputFile);

            // Nhận nội dung file
            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = dis.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
            }

            fos.close();
            dis.close();
            socket.close();

            // Cập nhật giao diện
            SwingUtilities.invokeLater(() -> {
                lblStatus.setText("Đã nhận file thành công!");
                DefaultTableModel model = (DefaultTableModel) tblServerFiles.getModel();
                model.addRow(new Object[]{fileName, "Client", new java.util.Date()});
                JOptionPane.showMessageDialog(this, "File đã được nhận và lưu tại D:\\Received\\");
            });

            // Ghi vào DB
            try {
                FileHistoryDAO dao = new FileHistoryDAO();
                dao.insertHistory(fileName, outputFile.getAbsolutePath(), "Client");
            } catch (Exception dbEx) {
                dbEx.printStackTrace();
                SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(this, "Không thể ghi vào cơ sở dữ liệu!"));
            }

        } catch (IOException ex) {
            ex.printStackTrace();
            SwingUtilities.invokeLater(() -> lblStatus.setText("Lỗi khi nhận file! Có thể cổng đã bị chiếm."));
        } finally {
            isListening = false;
            try {
                if (server != null) server.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }).start();
    }//GEN-LAST:event_btNhanActionPerformed

    private void btThoatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btThoatActionPerformed
                                      
    int confirm = JOptionPane.showConfirmDialog(this, 
        "Bạn có chắc muốn thoát chương trình?", 
        "Xác nhận", 
        JOptionPane.YES_NO_OPTION);
    if (confirm == JOptionPane.YES_OPTION) {
        System.exit(0);
    }
    }//GEN-LAST:event_btThoatActionPerformed

    private void btSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btSuaActionPerformed
    int row = tblServerFiles.getSelectedRow();
    if (row == -1) {
        JOptionPane.showMessageDialog(this, "Chọn một dòng để sửa!");
        return;
    }

    try {
        DefaultTableModel model = (DefaultTableModel) tblServerFiles.getModel();
        int fileId = (int) model.getValueAt(row, 0);

        String newName = JOptionPane.showInputDialog(this, "Nhập tên file mới:");
        String newPath = JOptionPane.showInputDialog(this, "Nhập đường dẫn mới:");

        if (newName == null || newPath == null || newName.trim().isEmpty() || newPath.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tên hoặc đường dẫn không hợp lệ!");
            return;
        }

        FileHistoryDAO dao = new FileHistoryDAO();
        dao.updateHistory(fileId, newName, newPath);
        JOptionPane.showMessageDialog(this, "Sửa thành công!");
        loadAllHistory();

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Lỗi khi sửa: " + e.getMessage());
    }
    }//GEN-LAST:event_btSuaActionPerformed

    private void btXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btXoaActionPerformed
    int row = tblServerFiles.getSelectedRow();
    if (row == -1) {
        JOptionPane.showMessageDialog(this, "Chọn một dòng để xóa!");
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(this,
        "Bạn có chắc muốn xóa dòng này?",
        "Xác nhận",
        JOptionPane.YES_NO_OPTION);

    if (confirm != JOptionPane.YES_OPTION) return;

    try {
        DefaultTableModel model = (DefaultTableModel) tblServerFiles.getModel();
        int fileId = (int) model.getValueAt(row, 0);

        FileHistoryDAO dao = new FileHistoryDAO();
        dao.deleteHistory(fileId);
        JOptionPane.showMessageDialog(this, "Xóa thành công!");
        loadAllHistory();

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Lỗi khi xóa: " + e.getMessage());
    }
    }//GEN-LAST:event_btXoaActionPerformed

    private void btSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btSearchActionPerformed
    String keyword = txtSearch.getText().trim();
    if (keyword.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Nhập từ khóa tìm kiếm!");
        return;
    }

    try {
        FileHistoryDAO dao = new FileHistoryDAO();
        ResultSet rs = dao.searchHistory(keyword);

        DefaultTableModel model = new DefaultTableModel(
            new Object[]{"FileID", "Tên File", "Người gửi", "Thời gian"}, 0
        );
        tblServerFiles.setModel(model);

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("FileID"),
                rs.getString("FileName"),
                rs.getString("UploadedBy"),
                rs.getTimestamp("UploadDate")
            });
        }

        tblServerFiles.removeColumn(tblServerFiles.getColumnModel().getColumn(0));

    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Lỗi SQL khi tìm kiếm: " + e.getMessage());
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Lỗi khi tìm kiếm: " + e.getMessage());
    }
    }//GEN-LAST:event_btSearchActionPerformed

    private void loadAllHistory() {
    try {
        FileHistoryDAO dao = new FileHistoryDAO();
        ResultSet rs = dao.getAllHistory();

        DefaultTableModel model = new DefaultTableModel(
            new Object[]{"FileID", "Tên File", "Người gửi", "Thời gian"}, 0
        );
        tblServerFiles.setModel(model);

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("FileID"),
                rs.getString("FileName"),
                rs.getString("UploadedBy"),
                rs.getTimestamp("UploadDate")
            });
        }

        // Ẩn cột ID nếu không muốn hiển thị
        tblServerFiles.removeColumn(tblServerFiles.getColumnModel().getColumn(0));

    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Lỗi SQL: " + e.getMessage());
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Lỗi khi tải dữ liệu từ DB: " + e.getMessage());
    }
    }
    
    public static void main(String args[]) {
    java.awt.EventQueue.invokeLater(() -> new Server().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btNhan;
    private javax.swing.JButton btSearch;
    private javax.swing.JButton btSua;
    private javax.swing.JButton btThoat;
    private javax.swing.JButton btXoa;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JTable tblServerFiles;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
