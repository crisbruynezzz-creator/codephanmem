package Gui_Nhan_File;

import java.sql.*;

public class FileHistoryDAO {
    private Connection conn;

    public FileHistoryDAO() throws Exception {
        // Kết nối SQL Server
        String url = "jdbc:sqlserver://localhost:1433;databaseName=FileTransferDB;encrypt=true;trustServerCertificate=true";
        String user = "sa";
        String password = "vxha15052006";
        conn = DriverManager.getConnection(url, user, password);
    }

    // Thêm lịch sử
    public void insertHistory(String fileName, String filePath, String uploadedBy) throws Exception {
        String sql = "INSERT INTO FileHistory (FileName, FilePath, UploadedBy, UploadDate) VALUES (?, ?, ?, GETDATE())";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, fileName);
        ps.setString(2, filePath);
        ps.setString(3, uploadedBy);
        ps.executeUpdate();
    }

    // Sửa lịch sử
    public void updateHistory(int fileId, String newName, String newPath) throws Exception {
        String sql = "UPDATE FileHistory SET FileName = ?, FilePath = ? WHERE FileID = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, newName);
        ps.setString(2, newPath);
        ps.setInt(3, fileId);
        ps.executeUpdate();
    }

    // Xóa lịch sử
    public void deleteHistory(int fileId) throws Exception {
        String sql = "DELETE FROM FileHistory WHERE FileID = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, fileId);
        ps.executeUpdate();
    }

    // Lấy toàn bộ lịch sử
    public ResultSet getAllHistory() throws Exception {
        String sql = "SELECT * FROM FileHistory ORDER BY FileID";
        Statement st = conn.createStatement();
        return st.executeQuery(sql);
    }

    //  Tìm kiếm theo ID, tên file, người gửi, thời gian
    public ResultSet searchHistory(String keyword) throws Exception {
        String sql = "SELECT * FROM FileHistory " +
                     "WHERE CAST(FileID AS NVARCHAR) LIKE ? " +
                     "   OR FileName LIKE ? " +
                     "   OR UploadedBy LIKE ? " +
                     "   OR CONVERT(NVARCHAR, UploadDate, 120) LIKE ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        String likeKeyword = "%" + keyword + "%";
        ps.setString(1, likeKeyword);
        ps.setString(2, likeKeyword);
        ps.setString(3, likeKeyword);
        ps.setString(4, likeKeyword);
        return ps.executeQuery();
    }
}

