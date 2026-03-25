import utils.DataConnect;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
         Connection con = DataConnect.openConnect();
         try {
             // B1: set auto commit = false
             con.setAutoCommit(false);
             // B2: Thuc hien cac cau lenh SQL
             String sqlBuy = """
                     UPDATE account SET balance = balance - ? WHERE id = ?
                     """;

             String sqlSell = """
                     UPDATE account SET balance = balance + ? WHERE id = ?
                     """;

             String sqlTransfers = """
                     INSERT INTO transfers (type, amount, account_id)
                     VALUES
                     (?, ?, ?)
                     """;

             int amountBuy = 10000000;
             int accountId = 1;
             int amountSell = 5000000;

             PreparedStatement prepareBuy = con.prepareStatement(sqlBuy);
             prepareBuy.setDouble(1, amountBuy);
             prepareBuy.setInt(2, accountId);
             PreparedStatement prepareSell = con.prepareStatement(sqlSell);
             prepareSell.setDouble(1, amountSell);
             prepareSell.setInt(2, accountId);
             PreparedStatement prepareTransfer = con.prepareStatement(sqlTransfers);
             prepareTransfer.setString(1, "Buy");
             prepareTransfer.setDouble(2, amountBuy);
             prepareTransfer.setDouble(3, accountId);

             // 2 lenh mua 10.000.000
             prepareBuy.executeUpdate();
             prepareBuy.executeUpdate();

             prepareTransfer.executeUpdate();
             prepareTransfer.executeUpdate();

             // 1 lenh ban 5.000.000
             prepareSell.executeUpdate();
             // B3: Thuc hien Commit
             con.commit();
         } catch (SQLException e) {
             // B3: Neu loi thi rollback
             con.rollback();
             System.err.println();
             System.err.println(e.getMessage());
         } finally {
             // B4: Thuc hien dong ket noi
             con.close();
         }
    }
}