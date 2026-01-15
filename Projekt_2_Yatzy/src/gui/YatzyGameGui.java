package gui;

import javafx.application.Application;
import javafx.scene.control.Alert;
import javafx.scene.control.Dialog;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import javafx.stage.Stage;

import java.util.Optional;
import java.util.Scanner;

public class YatzyGameGui extends Application {

    @Override
    public void start(Stage stage) {
        IntegerInputDialog noOfPlayers = new IntegerInputDialog();
        noOfPlayers.setTitle("Yatzy game");
        noOfPlayers.setHeaderText("No. of players");
        noOfPlayers.setContentText("Please input the number of players that want to play");

        Optional<String> amountOfPlayers = noOfPlayers.showAndWait();
        if(amountOfPlayers.isPresent()) {
            YatzyGui[] players = initializePlayers(Integer.parseInt(amountOfPlayers.get()), stage);
            for(int i = 0; i < 15; i++) {
                for(YatzyGui player : players) {
                    player.showAndWait();
                }
            }
            getResults(players);
        }
        stage.close();
    }

    public YatzyGui[] initializePlayers(int noOfPlayers, Stage stage) {
        YatzyGui[] players = new YatzyGui[noOfPlayers];

        for(int i = 0; i < noOfPlayers; i++) {

            //Get player name
            String name = "Player " + (i+1);
            TextInputDialog nameDialog = new TextInputDialog();
            nameDialog.setTitle("Name input");
            nameDialog.setContentText("Input the name of " + name);
            Optional<String> nameResult = nameDialog.showAndWait();
            if(nameResult.isPresent() && !nameResult.get().isEmpty()) {
                name = nameResult.get();
            }
            players[i] = new YatzyGui(name, stage);
        }
        return players;
    }

    public void getResults(YatzyGui[] players) {
        YatzyGui winner = players[0];

        for(YatzyGui player : players) {
            if(winner.getTotal() < player.getTotal()) {
                winner = player;
            }
        }

        Alert result = new Alert(Alert.AlertType.INFORMATION);
        result.setTitle("Winner");
        result.setHeaderText("Yatzy game winner");
        result.setContentText("Winner is " + winner.getName() + " with " + winner.getTotal() + " points");
        result.showAndWait();
    }
}
