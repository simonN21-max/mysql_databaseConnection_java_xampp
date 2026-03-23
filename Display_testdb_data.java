//Using PreparedStatement innterface
import java.sql.*;
public class Display_testdb_data {
    public static void main (String[] args) {
        //db connection details
        String url ="jdbc:mysql://Localhost:3307/testdb";
        String user ="root";
        String password ="";


        //Establishing connection
        Connection con = null;//defining connection object
        PreparedStatement ps = null;//defining prepaedstatement object
        try{
            con =DriverManager.getConnection(url, user, password);  //connection established
            System.out.println("Connected to database!");
        }catch(SQLException e){
            e.printStackTrace();
        System.out.println("Unable to connect to database");
    }

        try{
            ps = con.prepareStatement("SELECT * FROM users");
            ResultSet rs = ps.executeQuery(); //ResultSet used for SELECT operation queries

            System.out.println("ID | " + " Name    | " + " Age |  " + "\n");
            while(rs.next()){
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                System.out.println(id + "  |  " + name + "       "+ age + "    ");
            }
            rs.close();
            
        }
        catch (SQLException e) {
            e.printStackTrace();
        }finally{
            try {
                // Step 6: Close resources
                if (ps != null) ps.close();
                if (con != null) con.close();

                System.out.println("Resources closed.");

            } catch (SQLException e) {
                e.printStackTrace();
            }
            }
        }


    }
