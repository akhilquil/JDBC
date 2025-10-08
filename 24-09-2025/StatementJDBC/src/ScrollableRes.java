import java.sql.*;
import java.util.Scanner;
public class ScrollableRes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String url="jdbc:mysql://localhost:3306/cseh";
		String username="root";
		String password="cvr123";
		
		try {
			Statement stmt=null;
			ResultSet res=null;
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection(url,username,password);
			stmt=con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
			res=stmt.executeQuery("select * from student");
			res.next();
			System.out.print(res.getInt(1)+" ");
			System.out.println(res.getString(2));
			System.out.println();
			res.relative(5);
			System.out.println(res.getInt(1)+" "+res.getString(2));
			res.absolute(5);
			System.out.println(res.getInt(1)+" "+res.getString(2));
			System.out.println();
			while(res.previous()) {
				System.out.print(res.getInt(1)+" ");
				System.out.println(res.getString(2));
			}
			con.close();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

}
