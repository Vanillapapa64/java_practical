import java.sql.*;

public class DemoClass {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        String url = "jdbc:mysql://localhost:3306/studentsRecord";
        String uname = "root";
        String pass = "";
        String query = "select username from student where userid=3";
        
        Class.forName("com.mysql.jdbc.Driver");
        Connection con = DriverManager.getConnection(url,uname,pass);
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);
        
        rs.next();
        String name = rs.getString("username");
        
        System.out.println(name);
        
        st.close();
        con.close();
        
    }
}
