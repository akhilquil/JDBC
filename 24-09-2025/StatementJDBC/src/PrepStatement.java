import java.sql.*;
import java.util.Scanner;

public class PrepStatement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String url="jdbc:mysql://localhost:3306/cseh";
		String username="root";
		String password="cvr123";
		
		try {
			PreparedStatement stmt=null;
			ResultSet res=null;
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection(url,username,password);
			String ins="insert into student values(?,?)";
			String udt="update student set name='Aryan' where rollno=?";
			String dlt="delete from student where rollno=?";
			stmt=con.prepareStatement(ins);
			stmt.setInt(1, 25);
			stmt.setString(2, "Radhika");
			stmt.executeUpdate();
			res=stmt.executeQuery("select * from student");
			while(res.next()) {
				System.out.print(res.getInt("rollno")+" ");
				System.out.println(res.getString("name"));
			}
			System.out.println();
			System.out.println();
			
			stmt=con.prepareStatement(udt);
			stmt.setInt(1, 2);
			stmt.executeUpdate();
			res=stmt.executeQuery("select * from student");
			while(res.next()) {
				System.out.print(res.getInt("rollno")+" ");
				System.out.println(res.getString("name"));
			}
			System.out.println();
			System.out.println();
			
			stmt=con.prepareStatement(dlt);
			stmt.setInt(1, 6);
			stmt.executeUpdate();
			res=stmt.executeQuery("select * from student");
			while(res.next()) { 
				System.out.print(res.getInt("rollno")+" ");
				System.out.println(res.getString("name"));
			}
			
			
			
			
			
			con.close();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		sc.close();
	}

}
