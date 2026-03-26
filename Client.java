package Gui_Nhan_File;
import java.io.*;
import java.net.Socket;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
class Client extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Client.class.getName());

    public Client() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblClientFiles = new javax.swing.JTable();
        btThoat = new javax.swing.JButton();
        btGui = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblTitle.setBackground(new java.awt.Color(51, 153, 255));
        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitle.setText("Phần mềm gửi file – Client");
        lblTitle.setToolTipText("");
        lblTitle.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        lblTitle.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        tblClientFiles.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "Tên File", "Trạng thái"
            }
        ));
        jScrollPane1.setViewportView(tblClientFiles);

        btThoat.setBackground(new java.awt.Color(204, 204, 204));
        btThoat.setText("Thoát");
        btThoat.addActionListener(this::btThoatActionPerformed);

        btGui.setBackground(new java.awt.Color(51, 153, 255));
        btGui.setText("Gửi file");
        btGui.addActionListener(this::btGuiActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btGui, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btThoat, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 440, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8))
            .addComponent(lblTitle, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 454, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 283, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btGui, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(btThoat, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btGuiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btGuiActionPerformed
    JFileChooser chooser = new JFileChooser();
    int result = chooser.showOpenDialog(this);

    if (result == JFileChooser.APPROVE_OPTION) {
        String filePath = chooser.getSelectedFile().getAbsolutePath();
        String fileName = chooser.getSelectedFile().getName();

        DefaultTableModel model = (DefaultTableModel) tblClientFiles.getModel();
        int rowIndex = model.getRowCount(); // vị trí dòng mới
        model.addRow(new Object[]{fileName, "Đang gửi..."});

        try {
            sendFile(filePath);
            model.setValueAt("Đã gửi", rowIndex, 1); // cập nhật trạng thái
            JOptionPane.showMessageDialog(this, "File đã gửi thành công!");
        } catch (Exception e) {
            model.setValueAt("Lỗi khi gửi", rowIndex, 1);
            JOptionPane.showMessageDialog(this, "Lỗi khi gửi file!");
        }
    }
    }//GEN-LAST:event_btGuiActionPerformed

    private void btThoatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btThoatActionPerformed
                                         
    int confirm = JOptionPane.showConfirmDialog(this, 
        "Bạn có chắc muốn thoát chương trình?", 
        "Xác nhận", 
        JOptionPane.YES_NO_OPTION);
    if (confirm == JOptionPane.YES_OPTION) {
        System.exit(0);
    }
    }//GEN-LAST:event_btThoatActionPerformed

public void sendFile(String filePath) {
    try {
        Socket socket = new Socket("localhost", 8888);

        // Dùng DataOutputStream để gửi tên file trước
        DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
        String fileName = new File(filePath).getName();
        dos.writeUTF(fileName); // gửi tên file

        // Gửi nội dung file
        FileInputStream fis = new FileInputStream(filePath);
        byte[] buffer = new byte[4096];
        int bytesRead;
        while ((bytesRead = fis.read(buffer)) != -1) {
            dos.write(buffer, 0, bytesRead);
        }

        fis.close();
        dos.close();
        socket.close();

        JOptionPane.showMessageDialog(this, "File đã gửi thành công!");
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Lỗi khi gửi file!");
    }
}


    public static void main(String args[]) {
    java.awt.EventQueue.invokeLater(() -> new Client().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btGui;
    private javax.swing.JButton btThoat;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JTable tblClientFiles;
    // End of variables declaration//GEN-END:variables
}
