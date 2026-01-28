import java.time.LocalDate;

public class Book {
    private static int id;
    private static String titulli;
    private static String autori;
    private static int databotimit;
    private static String statusi;

    public Book(int id, String titulli, String autori, int databotimit, String statusi){
        this.id = id;
        this.titulli = titulli;
        this.autori = autori;
        this.databotimit = databotimit;
        this.statusi = statusi;
    }
    public Book(String titulli, String autori, int databotimit){
        this.titulli = titulli;
        this.autori =  autori;
        this.databotimit = databotimit;
        this.statusi = "Lire";
    }

    public static int getId(){return id;}
    public static String getTitulli(){return titulli;}
    public static String getAutori(){return autori;}
    public static int getDatabotimit(){return databotimit;}
    public static String getStatusi(){return statusi;}

    public void setId(int id){this.id = id;}
    public void setTitulli(String titulli){
        Book.titulli = titulli;}
    public void setAutori(String autori){
        Book.autori = autori;}
    public void setDatabotimit(int databotimit){
        Book.databotimit = databotimit;}
    public void setStatusi(String statusi){Book.statusi = statusi;}
}
