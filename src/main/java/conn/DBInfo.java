package conn;

public interface DBInfo {
    String dbUrl = "jdbc:oracle:thin:@localhost:1521:xe";
    String uName = System.getenv("BIKE_RENT_DB_USER");
    String pWord = System.getenv("BIKE_RENT_DB_PASSWORD");
}
