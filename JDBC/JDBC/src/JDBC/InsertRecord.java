package JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertRecord {

	public static void main(String[] args) throws SQLException {
		
		
		Connection con = null;
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/guvi","root","Princy!8825");
			PreparedStatement stmt = con.prepareStatement("insert into employee values (?, ?, ?, ?)");
			
			stmt.setInt(1, 101);
			stmt.setString(2, "Jenny");
			stmt.setInt(3, 25);
			stmt.setInt(4, 10000);
			
			stmt.executeUpdate();
			
			
			stmt.setInt(1, 102);
			stmt.setString(2, "Jacky");
			stmt.setInt(3, 30);
			stmt.setInt(4, 20000);
			
			stmt.executeUpdate();
			
			
			stmt.setInt(1, 103);
			stmt.setString(2, "Joe");
			stmt.setInt(3, 20);
			stmt.setInt(4, 40000);
			
			stmt.executeUpdate();
			
			
			stmt.setInt(1, 104);
			stmt.setString(2, "John");
			stmt.setInt(3, 40);
			stmt.setInt(4, 80000);
			
			stmt.executeUpdate();
			
			
			stmt.setInt(1, 105);
			stmt.setString(2, "Shameer");
			stmt.setInt(3, 25);
			stmt.setInt(4, 90000);
			
			stmt.executeUpdate();
			
			
			stmt.close();
			con.close();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		
	}
}
