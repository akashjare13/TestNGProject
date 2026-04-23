package DataBase;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class DatabaseTesting {

	public static void main(String[] args) throws SQLException, ClassNotFoundException {
		// TODO Auto-generated method stub
		
		String URL = "jdbc:mysql://localhost:3306/batch11to1march";
		String username="root";
		String password = "Akash@123";
		String add = "insert into softwaretesting(studid,studname,studper,DateOfBirth) values(11,\"jayesh\",84.22,2001);";
		String update = "update softwaretesting set DateOfBirth=1990 where studid=2;";
		String remove = "delete from softwaretesting where studid=11;";
		String like = "select * from softwaretesting where studname like '%a';";
		String avgper = "select avg(studper) from softwaretesting;";
		String multipleid = "select * from softwaretesting where studid in(1,3,4);";
		String between = "select * from softwaretesting where studper between 60.00 and 70.00;";
		String minper = "select min(studper) as per from softwaretesting;";
		String maxper ="select max(studper) as per from softwaretesting;";
		String concat ="select studid , concat(studname,', ',studper,', ',DateOfBirth) as details from softwaretesting;";
		//Class.forName("com.mysql.jdbc.Driver");
		Connection con = DriverManager.getConnection(URL, username, password);
		Statement stmt = con.createStatement();
		//int ins = stmt.executeUpdate(add);
		//int change = stmt.executeUpdate(update);
		//int dele = stmt.executeUpdate(remove);
		
		
		
		//ResultSet rs = stmt.executeQuery(like);
		//ResultSet rs = stmt.executeQuery(avgper);
		//ResultSet rs = stmt.executeQuery(multipleid);
		//ResultSet rs = stmt.executeQuery(between);
		//ResultSet rs = stmt.executeQuery(minper);
		//ResultSet rs = stmt.executeQuery(maxper);
		//ResultSet rs = stmt.executeQuery(concat);
		ResultSet rs = stmt.executeQuery("select * from softwaretesting;");
		
		
		while(rs.next()) {
			int id = rs.getInt(1);
			String fname = rs.getString(2);
			double per = rs.getDouble(3);
			int dates = rs.getInt(4);
			
			
			System.out.println(id+ "||"+ fname +"||"+ per+"||"+ dates);
			//System.out.println(id);
		}
		
		

	}

}