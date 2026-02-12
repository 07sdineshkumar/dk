
import javax.swing.*;
import java.sql.*;
public class dkk {
    public static void main(String[] args) throws SQLException {
        String url = "jdbc:mysql://localhost:3306/project";
        String user_name = "root";
        String password = "#Sdk 007";
        Connection con = DriverManager.getConnection(url,
                user_name, password);

        Statement st = con.createStatement();
        String sql = "insert into seminar values (1,'Team-1')";

        ResultSet rs = st.executeQuery(sql);
        while (rs.next()) {
            System.out.println(rs.getInt(1) + " " +
                    rs.getString(2) + " " +
                    rs.getInt(3));
        }
    }
        //System.out.println("MySQL is connected Successfully");
    }


