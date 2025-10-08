import java.sql.*;
import java.util.*;
public class TransactionDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url="jdbc:mysql://localhost:3306/cseh";
		String username="root";
		String password="cvr123";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection(url, username, password);
			Statement st=con.createStatement();
			ResultSet rs=st.executeQuery("select * from bankbalance");
			System.out.println("Data Before Transaction");
			System.out.println("*************");
			while(rs.next()) {
				System.out.println(rs.getString(1)+" "+rs.getInt(3));
			}
			con.setAutoCommit(false);
			st.executeUpdate("update bankbalance set balance=balance-10000 where name='Abhinay'");
			System.out.println("Update Successfull");
			System.out.println();
			System.out.println("Do you want to confirm the transaction");
			Scanner sc=new Scanner(System.in);
			String option=sc.next();
			if(option.equals("Yes")) {
				con.commit();
				System.out.println("Transaction Completed");
			}
			else {                                                         
				con.rollback();
				System.out.println("Rollback Successful");
			}
			System.out.println("Data after Transaction");
			System.out.println("**************");
			ResultSet rs1=st.executeQuery("select * from bankbalance");
			while(rs1.next()) {
				System.out.println(rs1.getString(1)+" "+rs1.getInt(3));
			}
			sc.close();
			st.close();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		

	}

}
