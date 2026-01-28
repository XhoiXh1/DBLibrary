import javax.swing.*;
import java.sql.SQLException;

public class Main{

    public static void main(String[]args) throws SQLException {
        BookService service = new BookService();

        while(true){
            String menu = """
                    1 - Shto liber
                    2 - Shfaq librat
                    3 - Huazo liber
                    4 - Kthe liber
                    5 - Dil
                    """;

            String zgjedhja = JOptionPane.showInputDialog(menu);

            if(zgjedhja == null){ break;}

            switch(zgjedhja){

                case "1" -> {
                    String titulli = JOptionPane.showInputDialog("Titulli: ");
                    String autori = JOptionPane.showInputDialog("Autori: ");
                    int viti = Integer.parseInt(JOptionPane.showInputDialog("Viti Botimit: "));

                    if(titulli.isEmpty() || autori.isEmpty()){
                        JOptionPane.showMessageDialog(null, "Te dhenat nuk mund te jene bosh!");
                    }else {
                        service.shtoLibrat(new Book(titulli, autori, viti));
                    }
                }

                case "2" -> service.shfaqLibrat();

                case "3" -> {
                    int id = Integer.parseInt(JOptionPane.showInputDialog("ID e librit: "));
                    service.huazoLibrat(id);
                }

                case "4" -> {
                    int id = Integer.parseInt(JOptionPane.showInputDialog("ID e librit: "));
                    service.ktheLibrat(id);
                }

                case "5" -> System.exit(0);

                default -> JOptionPane.showMessageDialog(null, "Zgjedhja e gabuar");
            }
        }
    }
}