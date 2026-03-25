package bai5;
import java.sql.*;
public class BenhNhanController {
    public void tiepNhanBenhNhan(String ten, int tuoi, int bedId, double tien) {
        Connection conn = null;
        try {
            conn = DatabaseHelper.getConnection();
            conn.setAutoCommit(false);

            String checkBed = "SELECT status FROM Giuong WHERE id = ?";
            PreparedStatement psCheck = conn.prepareStatement(checkBed);
            psCheck.setInt(1, bedId);

            ResultSet rs = psCheck.executeQuery();

            if (!rs.next()) {
                throw new Exception("Giường không tồn tại!");
            }

            String status = rs.getString("status");

            if (!status.equals("EMPTY")) {
                throw new Exception("Giường đã có người!");
            }

            String insertPatient = "INSERT INTO BenhNhan(ten, tuoi, bed_id) VALUES (?, ?, ?)";
            PreparedStatement ps1 = conn.prepareStatement(insertPatient, Statement.RETURN_GENERATED_KEYS);
            ps1.setString(1, ten);
            ps1.setInt(2, tuoi);
            ps1.setInt(3, bedId);

            int row1 = ps1.executeUpdate();
            if (row1 == 0) throw new Exception("Không thể thêm bệnh nhân!");

            ResultSet generatedKeys = ps1.getGeneratedKeys();
            int patientId = 0;
            if (generatedKeys.next()) {
                patientId = generatedKeys.getInt(1);
            }

            String updateBed = "UPDATE Giuong SET status = 'OCCUPIED' WHERE id = ?";
            PreparedStatement ps2 = conn.prepareStatement(updateBed);
            ps2.setInt(1, bedId);

            int row2 = ps2.executeUpdate();
            if (row2 == 0) throw new Exception("Không thể cập nhật giường!");

            String insertPayment = "INSERT INTO ThuTien(patient_id, amount) VALUES (?, ?)";
            PreparedStatement ps3 = conn.prepareStatement(insertPayment);
            ps3.setInt(1, patientId);
            ps3.setDouble(2, tien);

            int row3 = ps3.executeUpdate();
            if (row3 == 0) throw new Exception("Không thể thu tiền!");

            conn.commit();
            System.out.println(" Tiếp nhận bệnh nhân thành công!");

        } catch (Exception e) {
            System.out.println(" Lỗi: " + e.getMessage());
            if (conn != null) {
                try {
                    conn.rollback();
                    System.out.println(" Đã rollback dữ liệu!");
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