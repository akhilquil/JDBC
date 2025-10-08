import java.sql.*;
public class JdbcSelect {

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
			ResultSet res=stmt.executeQuery("select * from student");
			while(res.next()) {
				System.out.print(res.getInt("rollno")+" ");
				System.out.println(res.getString("name"));
			}
			con.close();
		}
		catch(Exception e) {
			System.out.println(e);
		}

	}

}
