import java.time.LocalDate;

public class Huazimi {
    private static int huazimId;
    private static int bookId;
    private static int dataMarrjes;
    private static int dataKthimit;

    public Huazimi(int bookId, int dataMarrjes, int dataKthimit) {
        this.bookId = bookId;
        this.dataMarrjes = dataMarrjes;
        this.dataKthimit = dataKthimit;
    }

    public Huazimi(int huazimId, int bookId, int dataMarrjes, int dataKthimit) {
        this.huazimId = huazimId;
        this.bookId = bookId;
        this.dataMarrjes = dataMarrjes;
        this.dataKthimit = dataKthimit;
    }

    public static int getHuazimId(){return huazimId;}
    public static int getBookId(){return bookId;}
    public static int getDataMarrjes(){return dataMarrjes;}
    public static int getDataKthimit(){return dataKthimit;}

    public void setHuazimId(int huazimId){this.huazimId = huazimId;}
    public void setBookId(int bookId){this.bookId = bookId;}
    public void setDataMarrjes(int dataMarrjes){this.dataMarrjes = dataMarrjes;}
    public void setDataKthimit(int dataKthimit){this.dataKthimit = dataKthimit;}
}
