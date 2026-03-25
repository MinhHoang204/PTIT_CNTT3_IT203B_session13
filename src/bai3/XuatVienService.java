package bai3;
import java.sql.*;

public class XuatVienService {
    public void xuatVienVaThanhToan(int maBenhNhan, double tienVienPhi) {
        Connection conn = null;
        try {
            conn = DatabaseManager.getConnection();
            conn.setAutoCommit(false); // Bắt đầu transaction

            String sqlGetBalance = "SELECT balance, bed_id FROM Patient WHERE id = ?";
            PreparedStatement psGet = conn.prepareStatement(sqlGetBalance);
            psGet.setInt(1, maBenhNhan);

            ResultSet rs = psGet.executeQuery();

            if (!rs.next()) {
                throw new Exception("Bệnh nhân không tồn tại!");
            }

            double balance = rs.getDouble("balance");
            int bedId = rs.getInt("bed_id");

            if (balance < tienVienPhi) {
                throw new Exception("Không đủ tiền để thanh toán!");
            }

            String sqlUpdateBalance =
                    "UPDATE Patient SET balance = balance - ? WHERE id = ?";
            PreparedStatement ps1 = conn.prepareStatement(sqlUpdateBalance);
            ps1.setDouble(1, tienVienPhi);
            ps1.setInt(2, maBenhNhan);

            int row1 = ps1.executeUpdate();

            if (row1 == 0) {
                throw new Exception("Không thể trừ tiền (Patient không tồn tại)");
            }

            String sqlUpdateBed =
                    "UPDATE Bed SET status = 'EMPTY' WHERE id = ?";
            PreparedStatement ps2 = conn.prepareStatement(sqlUpdateBed);
            ps2.setInt(1, bedId);
            int row2 = ps2.executeUpdate();
            if (row2 == 0) {
                throw new Exception("Không thể cập nhật giường!");
            }

            String sqlUpdatePatient =
                    "UPDATE Patient SET status = 'DISCHARGED' WHERE id = ?";
            PreparedStatement ps3 = conn.prepareStatement(sqlUpdatePatient);
            ps3.setInt(1, maBenhNhan);

            int row3 = ps3.executeUpdate();

            if (row3 == 0) {
                throw new Exception("Không thể cập nhật trạng thái bệnh nhân!");
            }
            conn.commit();
            System.out.println("Xuất viện và thanh toán thành công!");

        } catch (Exception e) {
            System.out.println("Lỗi: " + e.getMessage());
            if (conn != null) {
                try {
                    conn.rollback();
                    System.out.println("Đã rollback dữ liệu!");
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }

        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}