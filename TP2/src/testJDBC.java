import java.sql.*;

public class testJDBC {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/isimm_lab2";
        String user = "root";
        String password = "1:bringmytux";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to isimm_lab2 successfully!");

            //q2
            /*Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM students");
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String section = rs.getString("section");
                double grade = rs.getDouble("grade");
                System.out.println("ID: " + id);
                System.out.println("Name: " + name);
                System.out.println("Section: " + section);
                System.out.println("Grade: " + grade);
                System.out.println("-------------------");
            }
            rs.close();
            st.close();*/

            //q3
            /*String sql = "SELECT * FROM students WHERE section = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "GL");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Section: " + rs.getString("section"));
                System.out.println("Grade: " + rs.getDouble("grade"));
                System.out.println("-------------------");
            }
            rs.close();
            ps.close();*/

            //q4
            // 1. INSERT: Add a new student
            String sql1 = "INSERT INTO students (name, section, grade) VALUES (?, ?, ?)";
            PreparedStatement ps1 = con.prepareStatement(sql1);
            ps1.setString(1, "Ahmed");
            ps1.setString(2, "GL");
            ps1.setDouble(3, 16.5);
            int rowsInserted = ps1.executeUpdate();
            System.out.println("Inserted rows: " + rowsInserted);
            ps1.close();

            // 2. UPDATE: Modify a student's grade
            String sql2 = "UPDATE students SET grade = ? WHERE id = ?";
            PreparedStatement ps2 = con.prepareStatement(sql2);
            ps2.setDouble(1, 18.0);
            ps2.setInt(2, 1);
            int rowsUpdated = ps2.executeUpdate();
            System.out.println("Updated rows: " + rowsUpdated);
            ps2.close();

            // 3. DELETE: Remove a student
            String sql3 = "DELETE FROM students WHERE id = ?";
            PreparedStatement ps3 = con.prepareStatement(sql3);
            ps3.setInt(1, 5);
            int rowsDeleted = ps3.executeUpdate();
            System.out.println("Deleted rows: " + rowsDeleted);
            ps3.close();

            con.close();
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found!");
            e.printStackTrace();

        } catch (SQLException e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
        }

    }
}