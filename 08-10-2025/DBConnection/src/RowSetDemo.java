import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetProvider;
public class RowSetDemo {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		JdbcRowSet rowset=RowSetProvider.newFactory().createJdbcRowSet();
		rowset.setUrl("jdbc:mysql://localhost:3306/cseh");
		rowset.setUsername("root");
		rowset.setPassword("cvr123");
		rowset.setCommand("select * from bankbalance");
		rowset.execute();
		while(rowset.next()) {
			System.out.println(rowset.getString(1)+" "+rowset.getInt(2)+" "+rowset.getInt(3));
		}
		rowset.close();
		
	}

}
