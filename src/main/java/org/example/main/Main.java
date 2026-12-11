import org.example.Server.DevInit;
import org.example.timings.Timings;

import java.sql.*;

static class Scan {

    Scanner getScanner() {
        return new Scanner(System.in);
    }
}

void main(String[] args) throws SQLException, InterruptedException {

    if (args.length == 0) {
        onSetup();
    }
}

void onSetup() throws SQLException, InterruptedException {

    Scan sc = new Scan();
    Scanner todos = sc.getScanner();

    DevInit init = new DevInit();

    String URI = init.onConnection();
    String user = "postgres";
    String password = "";
    Connection conn = DriverManager.getConnection(URI, user, password);
    Timings time = new Timings();

    var value =
            conn.prepareStatement("INSERT INTO names (name) VALUES (?)");

    int length = todos.nextInt();

    for (int len = 0; len < length; len++) {

        System.out.print("SLEEPING..1. 2. 3.");
        time.Sleep();
        System.out.print("Enter Todo: " + len + "\n");
        todos.nextLine();
        String s = todos.nextLine();

        value.setString(1, "Todo: " + len + " " + s);

        value.executeUpdate();
        value.close();
    }
}