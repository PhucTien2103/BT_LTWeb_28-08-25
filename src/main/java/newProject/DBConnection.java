package newProject;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	private final String serverName = "localhost";
    private final String dbName = "LAPTRINH";
    private final String portNumber = "1433";
    private final String instance = "";
    private final String userID = "sa";
    private final String password = "123456";
    
    public Connection getConnection() throws Exception {
    	String url = "jdbc:sqlserver://" + serverName + "\\" + instance + ":" + portNumber + ";databaseName=" + dbName;
    	if (instance == null || instance.trim().isEmpty())
    	url = "jdbc:sqlserver://"+serverName+":"+portNumber+";encrypt=true;trustServerCertificate=true;databaseName="+dbName;
    	Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
    	return DriverManager.getConnection(url, userID, password);
    }	
	
    public static void main(String[] args) {
        try {
            Connection conn = new DBConnection().getConnection();
            if (conn != null) {
                System.out.println("✅ Kết nối thành công!");
            } else {
                System.out.println("❌ Kết nối thất bại (Connection null)");
            }
        } catch (java.sql.SQLException e) {
            System.out.println("❌ Lỗi kết nối SQL:");
            System.out.println("SQLState: " + e.getSQLState());
            System.out.println("Error Code: " + e.getErrorCode());
            System.out.println("Message: " + e.getMessage());
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            System.out.println("❌ Không tìm thấy Driver JDBC: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("❌ Lỗi khác: " + e.getMessage());
            e.printStackTrace();
        }
    }
}