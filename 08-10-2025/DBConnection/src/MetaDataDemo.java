import java.sql.*;
public class MetaDataDemo {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		String url="jdbc:mysql://localhost:3306/cseh";
		String username="root";
		String password="cvr123";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection(url, username, password);
			DatabaseMetaData dbmd=con.getMetaData();
			System.out.println("Database Name:"+dbmd.getDatabaseProductName());
			System.out.println("Database Version: "+dbmd.getDatabaseProductVersion());
			System.out.println("Database Major Version: "+dbmd.getDatabaseMajorVersion());
			System.out.println("Database Minor Version: "+dbmd.getDatabaseMinorVersion());
			System.out.println("Driver Name: "+dbmd.getDriverName());
			System.out.println("Driver Version: "+dbmd.getDriverVersion());
			con.close();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

}
