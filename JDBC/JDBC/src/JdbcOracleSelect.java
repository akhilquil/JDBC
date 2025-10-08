import java.sql.*;

public class JdbcOracleSelect {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url="jdbc:oracle:thin:@//127.0.0.1:1521/XE";
		String username="system";
		String password="cvr123";
		System.out.println("Connected Successfully");
		try {
			Class.forName("oracle.jdbc.OracleDriver");
			Connection con=DriverManager.getConnection(url,username,password);
			Statement stmt=con.createStatement();
			System.out.println("Connected Successfully");
			ResultSet res=stmt.executeQuery("select * from parent");
			while(res.next()) {
				System.out.print(res.getInt("rollno")+" ");
				System.out.println(res.getString("name"));
			}
			System.out.println("Inserted Successfully");
		}
		catch(Exception e) {
			System.out.println(e);
		}
	}

}
