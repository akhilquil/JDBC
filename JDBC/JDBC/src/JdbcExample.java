import java.sql.*;
public class JdbcExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url="jdbc:mysql://localhost:3306/cseh";
		String username="root";
		String password="cvr123";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection(url,username,password);
			Statement stmt=con.createStatement();
			System.out.println("Connected Successfully");
			stmt.executeUpdate("create table student(rollno int,name varchar(15))");
			con.close();
		}
		catch(Exception e) {
			System.out.println(e);
		}

	}

}
