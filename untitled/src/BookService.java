import java.sql.*;
public class BookService {

    public void shtoLibrat(Book book){
        String sql = "INSERT INTO Libra(Id, Titulli, Autori, VitiBotimit, Statusi)" +
                "VALUES(?,?,?,?,?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)){
            ps.setString(1, Book.getTitulli());
            ps.setString(2, Book.getAutori());
            ps.setInt(3, Book.getDatabotimit());
            ps.setString(4, Book.getStatusi());

            ps.executeUpdate();
            System.out.println("Libri u shtua me sukses");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void shfaqLibrat(){
        String sql = "SELECT * FROM Libra";

        try (Connection c = DBConnection.getConnection()) {
            Statement st = c.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while(rs.next()){
                System.out.println(
                  rs.getInt("id") + " | " +
                          rs.getString("titulli") + " | " +
                          rs.getString("autori") + " | " +
                          rs.getInt("data_botimit") + " | " +
                          rs.getString("statusi")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void huazoLibrat(int id) throws SQLException {
        String check = "SELECT Statusi FROM Libra WHERE Id=?";
        String update = "UPDATE librat SET statusi='Huazuar' WHERE Id=?";

        try(Connection c = DBConnection.getConnection();
        PreparedStatement ps = c.prepareStatement(check) ){
            ps.setInt(1, Book.getId());
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                if(rs.getString("statusi").equals("Huazuar")){
                    System.out.println("Libri eshte i huazuar");
                } else{
                    PreparedStatement ps2 = c.prepareStatement(update);
                    ps2.setInt(1, Book.getId());
                    ps2.executeUpdate();
                    System.out.println("Libri u huazua me sukses");
                }
            } else{
                System.out.println("Libri nuk ekziston!");
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    public void ktheLibrat(int id) throws SQLException {
        String sql = "UPDATE Libra SET Statusi='Lire' WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Libri u kthye!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
