import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ToolDAO {

    public static void getAllTools() {

        try {

            Connection conn =
                    DBConnection.getConnection();

            String query =
                    "SELECT * FROM software_tools";

            Statement stmt =
                    conn.createStatement();

            ResultSet rs =
                    stmt.executeQuery(query);


            while (rs.next()) {

                System.out.println(

                        rs.getInt("tool_id")
                        + " | "

                        + rs.getString("tool_name")
                        + " | "

                        + rs.getDouble("rating")
                );
            }

            conn.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}