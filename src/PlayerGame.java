import java.sql.Date;

public class PlayerGame {
    public int playerGameId;
    public String playerName;
    public String gameTitle;
    public Date playingDate;
    public int score;
    MyConnection db = new MyConnection();

    public PlayerGame(int id, String name, String game, Date date, int sc) {
        playerGameId = id;
        playerName = name;
        gameTitle = game;
        playingDate = date;
        score = sc;

    }

    public int getPlayerGameId() {
        return playerGameId;
    }

    public String getPlayerName() {
        return playerName;
    }
    public String getGameTitle() {
        return  gameTitle;
    }
    public String getPlayingDate() {
        return playingDate.toString();
    }
    public int getScore() {
        return score;
    }
}
