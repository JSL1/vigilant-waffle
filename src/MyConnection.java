import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.sql.Date;

public class MyConnection {
    private static final String URL = "jdbc:oracle:thin:@199.212.26.208:1521:SQLD";
    private static final String USER = "COMP214_M26_ers_4";
    private static final String PASSWORD = "password";

    public static void main(String[] args) {
        Connection con = null;
        Statement stat = null;
        try {
            con = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("connected to the db");

            stat = con.createStatement();

            String query1 = "SELECT * FROM JA_GAME";
            ResultSet result = stat.executeQuery(query1);

            while (result.next()) {
                int id = result.getInt("GAME_ID");
                String name = result.getString("GAME_TITLE");
                System.out.println("ID: " + id + ", Name: " + name);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (stat != null) stat.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public ArrayList<PlayerGame> getPlayerGames() {
        ArrayList<PlayerGame> playerGames = new ArrayList<>();

        try {

            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            Statement stat = con.createStatement();

            //USE a JOIN to populate our main table
            ResultSet rs =
                    stat.executeQuery("SELECT * FROM JA_HIGH_SCORES");

            while (rs.next()) {

                PlayerGame playerGame = new PlayerGame(
                        rs.getInt("ID"),
                        rs.getString("PLAYER"),
                        rs.getString("GAME"),
                        rs.getDate("DATE_PLAYED"),
                        rs.getInt("SCORE")
                );
                playerGames.add(playerGame);
            }

            rs.close();
            stat.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return playerGames;
    }

    public void insertScore(PlayerGame entry) {
        try {

            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            Statement stat = con.createStatement();

            String query = "INSERT INTO JA_HIGH_SCORES VALUES(" + entry.getPlayerGameId() + ", '" + entry.getPlayerName() + "', '" + entry.getGameTitle() + "', "
                    + null + ", " + entry.getScore() + ")";
            //use INSERT to create an entry
            ResultSet rs =
                    stat.executeQuery(query);
            rs.close();
            stat.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //delete score from table
    public void deleteScore(int Id) {
        try {
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            Statement stat = con.createStatement();

            String query = "DELETE FROM JA_HIGH_SCORES WHERE ID = " + Id;
            ResultSet rs = stat.executeQuery(query);
            rs.close();
            stat.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //update score entry
    public void updateScore(PlayerGame newEntry) {
        try {
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            Statement stat = con.createStatement();

            String query = "UPDATE JA_HIGH_SCORES SET PLAYER = '"
                    + newEntry.playerName + "', " + "GAME = '" + newEntry.gameTitle + "', "
                    + "SCORE = " + newEntry.score + " WHERE ID = " + newEntry.playerGameId;

            ResultSet rs = stat.executeQuery(query);
            rs.close();
            stat.close();
            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
