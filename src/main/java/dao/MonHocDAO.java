package dao;

import model.MonHoc;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MonHocDAO {

    // ================================
    // 1. LẤY TẤT CẢ MÔN HỌC
    // ================================
    public List<MonHoc> getAll() {

        List<MonHoc> list = new ArrayList<>();

        String sql = "SELECT MaMH, TenMH, SoTinChi " +
                     "FROM MONHOC " +
                     "ORDER BY MaMH";

        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                MonHoc mh = new MonHoc();

                mh.setMaMH(rs.getString("MaMH"));
                mh.setTenMH(rs.getString("TenMH"));
                mh.setSoTinChi(rs.getInt("SoTinChi"));

                list.add(mh);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // ================================
    // 2. THÊM MÔN HỌC
    // ================================
    public boolean insert(MonHoc mh) {

        String sql =
                "INSERT INTO MONHOC(MaMH, TenMH, SoTinChi) " +
                "VALUES (?, ?, ?)";

        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, mh.getMaMH());
            ps.setString(2, mh.getTenMH());
            ps.setInt(3, mh.getSoTinChi());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // ================================
    // 3. CẬP NHẬT MÔN HỌC
    // ================================
    public boolean update(MonHoc mh) {

        String sql =
                "UPDATE MONHOC " +
                "SET TenMH = ?, SoTinChi = ? " +
                "WHERE MaMH = ?";

        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, mh.getTenMH());
            ps.setInt(2, mh.getSoTinChi());
            ps.setString(3, mh.getMaMH());
            
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // ================================
    // 4. XÓA MÔN HỌC
    // ================================
    public boolean delete(String maMH) throws SQLException {

        String sql =
                "DELETE FROM MONHOC " +
                "WHERE MaMH = ?";

        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, maMH);

            return ps.executeUpdate() > 0;

        }
    }

    // ================================
    // 5. TÌM KIẾM MÔN HỌC
    // ================================
    public List<MonHoc> search(String keyword) {

        List<MonHoc> list = new ArrayList<>();

        String sql ="SELECT MaMH, TenMH, SoTinChi " +
                     "FROM MONHOC " +
                     "WHERE MaMH LIKE ? " +
                     " OR TenMH LIKE ? " +
                     "ORDER BY MaMH";

        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            String value = "%" + keyword + "%";

            ps.setString(1, value);
            ps.setString(2, value);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    MonHoc mh = new MonHoc();
                    mh.setMaMH(rs.getString("MaMH"));
                    mh.setTenMH(rs.getString("TenMH"));
                    mh.setSoTinChi(rs.getInt("SoTinChi"));
                    list.add(mh);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // ================================
    // 6. TÌM THEO MÃ MÔN HỌC
    // ================================
    public MonHoc findById(String maMH) {

        String sql =
                "SELECT MaMH, TenMH, SoTinChi " +
                "FROM MONHOC " +
                "WHERE MaMH = ?";
        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, maMH);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                MonHoc mh = new MonHoc();
                mh.setMaMH(rs.getString("MaMH"));
                mh.setTenMH(rs.getString("TenMH"));
                mh.setSoTinChi(rs.getInt("SoTinChi"));
                return mh;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // ================================
    // 7. KIỂM TRA MÃ MÔN HỌC ĐÃ TỒN TẠI CHƯA
    // ================================
    public boolean checkExists(String maMH) {
        return findById(maMH) != null;
    }

    public static void main(String[] args) {
        MonHocDAO mhDAO = new MonHocDAO();
        for(var mh : mhDAO.getAll()) {
            System.out.println(mh);
        }
    }
}