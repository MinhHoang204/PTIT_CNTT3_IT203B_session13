package bai4;
import java.sql.*;
import java.util.*;

public class DashboardService {
    public List<BenhNhanDTO> getDashboardData() {
        List<BenhNhanDTO> result = new ArrayList<>();
        Map<Integer, BenhNhanDTO> map = new LinkedHashMap<>();

        String sql = "SELECT bn.maBenhNhan, bn.tenBenhNhan, " +
                "dv.maDichVu, dv.tenDichVu " +
                "FROM BenhNhan bn " +
                "LEFT JOIN DichVuSuDung dv " +
                "ON bn.maBenhNhan = dv.maBenhNhan";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int maBN = rs.getInt("maBenhNhan");

                // Nếu chưa có trong map → tạo mới
                if (!map.containsKey(maBN)) {
                    BenhNhanDTO bn = new BenhNhanDTO();
                    bn.setMaBenhNhan(maBN);
                    bn.setTenBenhNhan(rs.getString("tenBenhNhan"));
                    bn.setDsDichVu(new ArrayList<>());

                    map.put(maBN, bn);
                }
                int maDV = rs.getInt("maDichVu");

                // Nếu NULL → getInt trả 0 → cần check thêm
                if (!rs.wasNull()) {
                    DichVu dv = new DichVu();
                    dv.setMaDichVu(maDV);
                    dv.setTenDichVu(rs.getString("tenDichVu"));

                    map.get(maBN).getDsDichVu().add(dv);
                }
            }

            result.addAll(map.values());

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }
}