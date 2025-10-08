import java.sql.*;

public class JdbcOracleInsert {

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
			stmt.executeUpdate("insert into parent values(1,'Abhi')");
			stmt.executeUpdate("insert into parent values(2,'Shiva')");
			stmt.executeUpdate("insert into parent values(3,'Jd')");
			System.out.println("Inserted Successfully");
		}
		catch(Exception e) {
			System.out.println(e);
		}

	}

}
