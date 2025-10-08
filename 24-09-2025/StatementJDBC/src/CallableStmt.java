import java.sql.*;
import java.util.Scanner;
public class CallableStmt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String url="jdbc:mysql://localhost:3306/cseh";
		String username="root";
		String password="cvr123";
		
		try {
			CallableStatement cs=null;
			ResultSet res=null;
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection(url,username,password);
			String sel="{call getName(?,?)}";
			String ins="{call setName(?,?)}";
			String udt="{call upName(?,?)}";
			String del="{call delName(?)}";
			cs=con.prepareCall("{call getName(?,?)}");
			cs.setInt(1, 12);
			cs.registerOutParameter(2, Types.NVARCHAR);
			cs.execute();
			System.out.println(cs.getString(2));
			
			cs=con.prepareCall(ins);
			cs.setInt(1, 26);
			cs.setString(2, "Yuvi");
			cs.execute();
			
			cs=con.prepareCall(udt);
			cs.setInt(1,25);
			cs.setString(2, "Rakesh");
			cs.execute();
			
			cs=con.prepareCall(del);
			cs.setInt(1, 3);
			cs.execute();
			
			
			
			con.close();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		sc.close();

	}

}
