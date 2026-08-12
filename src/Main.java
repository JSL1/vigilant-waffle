/*
    Author: Jeremy St Pierre #301540695 FOR COMP228
    LAB 5: Demonstrating CRUD and JDBC with JAVAFX
*/
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.sql.Date;


public class Main extends Application {

    MyConnection db = new MyConnection();
    TableView<PlayerGame> table = new TableView<>();
    @Override
    public void start(Stage stage) {

        VBox mainLayout = new VBox(100);
        mainLayout.getStyleClass().add("body");
        mainLayout.setAlignment(Pos.CENTER);
        HBox top = new HBox(100);
        VBox inputsView = new VBox(50);
        HBox header = new HBox(20);
        HBox playerEntryBox = new HBox(10);
        HBox gameEntryBox = new HBox(10);
        HBox scoreEntryBox = new HBox(10);
        VBox buttonsView = new VBox(50);
        HBox submitBox = new HBox(10);
        HBox deleteBox = new HBox(10);
        HBox editBox = new HBox(10);

        inputsView.getChildren().addAll(playerEntryBox, gameEntryBox, scoreEntryBox);
        buttonsView.getChildren().addAll(submitBox, deleteBox, editBox);
        top.getChildren().addAll(inputsView, buttonsView);

        header.setAlignment(Pos.CENTER);
        playerEntryBox.setAlignment(Pos.CENTER);
        gameEntryBox.setAlignment(Pos.CENTER);
        scoreEntryBox.setAlignment(Pos.CENTER);
        submitBox.setAlignment(Pos.CENTER);
        deleteBox.setAlignment(Pos.CENTER);
        editBox.setAlignment(Pos.CENTER);
        top.setAlignment(Pos.CENTER);

        //header and message text
        Label messageText = new Label("To delete an entry, select the score from the table and press \"Delete Entry\"." +
                "To edit an entry, select an entry from the table, enter the new values and press \"Edit Entry\".");
        messageText.getStyleClass().add("message");
        HBox message = new HBox(10);
        message.setAlignment(Pos.CENTER);
        message.getChildren().addAll(messageText);
        Label h = new Label("JABBA's Arcade Best Scores");
        h.getStyleClass().add("title");
        header.getChildren().add(h);

        //Player credentials
        Label nameLabel = new Label("First Name");
        TextField nameField = new TextField();
        playerEntryBox.getChildren().addAll(nameLabel, nameField);

        //Game credentials
        Label gameLabel = new Label("Game: ");
        TextField gameField = new TextField();
        gameEntryBox.getChildren().addAll(gameLabel, gameField);

        //Score credentials
        Label scoreLabel = new Label("Score: ");
        TextField scoreField = new TextField();
        scoreEntryBox.getChildren().addAll(scoreLabel, scoreField);

        Button submitButton = new Button("Submit Score");
        submitBox.getChildren().addAll(submitButton);

        Button deleteButton = new Button("Delete Score");
        deleteBox.getChildren().addAll(deleteButton);

        Button editButton = new Button("Edit Entry");
        editBox.getChildren().addAll(editButton);

        //table view
        TableColumn<PlayerGame, Integer> idColumn =
                new TableColumn<>("ID");

        TableColumn<PlayerGame,String> titleColumn =
                new TableColumn<>("Game");

        TableColumn<PlayerGame, String> nameColumn =
                new TableColumn<>("Player");

        TableColumn<PlayerGame, Integer> scoreColumn =
                new TableColumn<>("Score");

        idColumn.setCellValueFactory(new PropertyValueFactory<>("playerGameId"));
        titleColumn.setCellValueFactory(new PropertyValueFactory<>("gameTitle"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("playerName"));
        scoreColumn.setCellValueFactory(new PropertyValueFactory<>("score"));
        table.getColumns().addAll(idColumn, titleColumn, nameColumn, scoreColumn);

        //refresh table function
        VBox tableViewBox = new VBox(table);
        tableViewBox.setAlignment(Pos.CENTER);

        ObservableList<PlayerGame> list =
                FXCollections.observableArrayList(db.getPlayerGames());
        table.setItems(list);

        //submit button logic
        submitButton.setOnAction(e -> {
            db.insertScore(
                    new PlayerGame(
                            db.getPlayerGames().size() + 1,
                            nameField.getText(),
                            gameField.getText(),
                            new Date(2026, 01, 01),
                            Integer.parseInt(scoreField.getText())
                    )
            );
            refreshTable();
            messageText.setText("Score added successfully!");
        });

        //delete button logic
        deleteButton.setOnAction(e -> {
            PlayerGame selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                db.deleteScore(selected.getPlayerGameId());
            }
            refreshTable();
            messageText.setText("Entry deleted successfully!");
        });

        //edit button logic
        editButton.setOnAction(e -> {
            PlayerGame selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                db.updateScore(new PlayerGame(
                        selected.playerGameId,
                        nameField.getText(),
                        gameField.getText(),
                        new Date(2026, 01, 01),
                        Integer.parseInt(scoreField.getText()))
                );
            }
            refreshTable();
            messageText.setText("Entry updated successfull!");
        });


        mainLayout.getChildren().addAll(header, message, top, tableViewBox);

        Scene scene = new Scene(mainLayout, 1200, 800);
        scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());

        stage.setTitle("Player score database");
        stage.setScene(scene);
        stage.show();
    }

    public void refreshTable() {
        table.setItems(FXCollections.observableArrayList(db.getPlayerGames()));
    }

    public static void main (String[] args) {
        launch();
    }
}

