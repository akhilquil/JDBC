import java.sql.*;
public class MetaDataEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url="jdbc:mysql://localhost:3306/cseh";
		String username="root";
		String password="cvr123";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection(url, username, password);
			Statement st=con.createStatement();
			ResultSet rs=st.executeQuery("select * from student");
			ResultSetMetaData rsmd=rs.getMetaData();
			System.out.println(rsmd.getColumnCount());
			for(int i=1;i<=rsmd.getColumnCount();i++) {
				System.out.println(rsmd.getColumnName(i));
				System.out.println(rsmd.getColumnType(i));
				System.out.println(rsmd.getColumnTypeName(i));
				System.out.println(rsmd.getColumnDisplaySize(i));
				System.out.println(rsmd.isNullable(i));
				System.out.println(rsmd.isAutoIncrement(i));
			}
			st.close();
			con.close();
		}
		catch(Exception e) {
			e.printStackTrace();
		}

	}

}
