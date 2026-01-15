package gui;


import com.sun.scenario.effect.impl.sw.java.JSWBlend_BLUEPeer;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Background;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import model.YatzyDice;

import java.awt.*;


public class YatzyGui extends Application {


	@Override
	public void start(Stage stage) {
		stage.setTitle("Yatzy");
		GridPane pane = new GridPane();
		this.initContent(pane);

		Scene scene = new Scene(pane);
		stage.setScene(scene);
		stage.setResizable(false);
		stage.show();
	}

	// -------------------------------------------------------------------------

	// Shows the face values of the 5 dice.
	private TextField[] txfValues;
	// Shows the hold status of the 5 dice.
	private CheckBox[] chbHolds;
	// Shows the results previously selected .
	// For free results (results not set yet), the results
	// corresponding to the actual face values of the 5 dice are shown.
	private TextField[] txfResults;
	// Shows points in sums, bonus and total.
	private TextField txfSumSame, txfBonus, txfSumOther, txfTotal;
	// Shows the number of times the dice has been rolled.
	private Label lblRolled;

	private boolean[] finished = new boolean[15];

	private Button btnRoll;

	private int fieldFinished = 0;

	private void initContent(GridPane pane) {
		pane.setGridLinesVisible(false);
		pane.setPadding(new Insets(10));
		pane.setHgap(10);
		pane.setVgap(10);

		// ---------------------------------------------------------------------

		GridPane dicePane = new GridPane();
		pane.add(dicePane, 0, 0);
		dicePane.setGridLinesVisible(false);
		dicePane.setPadding(new Insets(10));
		dicePane.setHgap(10);
		dicePane.setVgap(10);
		dicePane.setStyle("-fx-border-color: black");

		// initialize txfValues, chbHolds, btnRoll and lblRolled
		// TODO

		txfValues = new TextField[5];
		for (int i = 0; i < txfValues.length; i++) {
			txfValues[i] = new TextField();
			txfValues[i].setPrefWidth(75);
			txfValues[i].setPrefHeight(75);
			txfValues[i].setEditable(false);
			txfValues[i].setText("" + 0);
			txfValues[i].setFont(new Font(35));
			txfValues[i].setAlignment(Pos.CENTER);
			dicePane.add(txfValues[i], i, 0);

		}
		chbHolds = new CheckBox[5];
		for (int i = 0; i < chbHolds.length; i++) {
			chbHolds[i] = new CheckBox();
			chbHolds[i].setPrefHeight(20);
			chbHolds[i].setPrefWidth(10);
			dicePane.add(chbHolds[i], i, 1);
			Label hold = new Label("Hold");
			chbHolds[i].setDisable(true);
			dicePane.add(hold, i, 1);
			GridPane.setMargin(hold, new Insets(2, 3, 2, 20));

		}

		btnRoll = new Button("Roll");
		btnRoll.setMaxWidth(75);
		btnRoll.setFont(new Font(20));
		dicePane.add(btnRoll, 3, 4, 3, 4);
		btnRoll.setOnAction(event -> rollAction());
		lblRolled = new Label("Rolled: " + yatzy.getThrowCount());
		dicePane.add(lblRolled, 4, 4, 4, 5);


		// ---------------------------------------------------------------------

		GridPane scorePane = new GridPane();
		pane.add(scorePane, 0, 1);
		scorePane.setGridLinesVisible(false);
		scorePane.setPadding(new Insets(10));
		scorePane.setVgap(0);
		scorePane.setHgap(10);
		scorePane.setStyle("-fx-border-color: black");
		int w = 50; // width of the text fields

		// Initialize labels for results, txfResults,
		// labels and text fields for sums, bonus and total.

		String[] labels = {"1-s", "2-s", "3-s", "4-s", "5-s", "6-s", "One pair", " Two pair", "Three same",
				"Four same", "Full House", "Small straight", "Large straight", "Chance", "Yatzy"};

		txfResults = new TextField[15];
		for (int i = 0; i < txfResults.length; i++) {
			Label label = new Label(labels[i]);
			scorePane.add(label, 0, i);
			txfResults[i] = new TextField();
			txfResults[i].setPrefWidth(50);
			txfResults[i].setPrefHeight(10);
			txfResults[i].setEditable(false);
			txfResults[i].setText("" + 0);
			txfResults[i].setId("" + i);
			finished[i] = false;
			scorePane.add(txfResults[i], 1, i);
			txfResults[i].setOnMouseClicked(event -> this.chooseFieldAction(event));
		}
		scorePane.add(new Label("Sum"), 2, 14);
		txfSumOther = new TextField("0");
		txfSumOther.setPrefWidth(50);
		scorePane.add(txfSumOther, 3, 14);

		scorePane.add(new Label("Sum"), 2, 5);
		txfSumSame = new TextField("0");
		txfSumSame.setPrefWidth(50);
		scorePane.add(txfSumSame, 3, 5);

		scorePane.add(new Label("Bonus"), 4, 5);
		txfBonus = new TextField("0");
		txfBonus.setPrefWidth(50);
		scorePane.add(txfBonus, 5, 5);

		scorePane.add(new Label("Total"), 4, 14);
		txfTotal = new TextField("0");
		txfTotal.setPrefWidth(50);
		scorePane.add(txfTotal, 5, 14);

	}

	// -------------------------------------------------------------------------

	private YatzyDice yatzy = new YatzyDice();

	// Create a method for btnRoll's action.
	// Hint: Create small helper methods to be used in the action method.
	public void rollAction() {
		boolean[] holds = new boolean[5];
		for (int i = 0; i < 5; i++) {
			if (chbHolds[i].isSelected()) {
				holds[i] = true;
			} else {
				holds[i] = false;
			}
		}
		yatzy.throwDice(holds);
		updateValues();

		lblRolled.setText("Rolled: " + yatzy.getThrowCount());
		updateResult();

		if(yatzy.getThrowCount() == 1) {
			for (int i = 0; i < chbHolds.length ; i++) {
				chbHolds[i].setDisable(false);

			}
		}
		
		if (yatzy.getThrowCount() == 3) {
			btnRoll.setDisable(true);
		}
	}

	private void updateValues(){
		int[] values = yatzy.getValues();
		for (int i = 0; i < 5; i++) {
			txfValues[i].setText(" " + values[i]);
		}

	}

	public void updateResult() {
		int[] results = yatzy.getResults();

		for (int i = 0; i < 15; i++) {
			if (!finished[i]) {
				txfResults[i].setText("  " + results[i]);
			}
		}
	}

	public void chooseFieldAction(MouseEvent event) {
		TextField txt = (TextField) event.getSource();
		int id = Integer.parseInt(txt.getId());
		if (!finished[id] && !txfValues[0].getText().trim().equals("" + 0)) {
			finished[id] = true;
			int value = yatzy.getResults()[id];
			txt.setStyle("-fx-background-color: Pink;");
			yatzy.resetThrowCount();
			boolean [] noHolds = {false, false, false, false, false};
			yatzy.throwDice(noHolds);
			updateValues();
			lblRolled.setText(("Rolled: " + yatzy.getThrowCount()));
			btnRoll.setDisable(false);
			fieldFinished++;

			if (id < 6) {
				int sum = Integer.parseInt(txfSumSame.getText());
				sum += value;
				txfSumSame.setText("" + sum);

				if (sum >= 63) {
					txfBonus.setText("" + 50);
				}
			} else {
				int sum = Integer.parseInt(txfSumOther.getText());
				sum += value;
				txfSumOther.setText("" + sum);
			}
			for (int i = 0; i < txfValues.length; i++) {
				//Fravælg og disabler chat boxene
				txfValues[i].setText(txfValues[i].getText());
				chbHolds[i].setSelected(false);
				
			}

			updateResult();
				//Hvis total
				int total = Integer.parseInt(txfSumSame.getText()) + Integer.parseInt(txfSumOther.getText())
						+ Integer.parseInt(txfBonus.getText());
				txfTotal.setText(String.valueOf(total));
			}

			if (fieldFinished == 15 ){
				Alert result = new Alert(Alert.AlertType.INFORMATION);
				result.setTitle("Game Finished");
				result.setHeaderText("Du er færdig");
				result.showAndWait();
			}
		}
	}



	// -------------------------------------------------------------------------

	// Create a method for mouse click on one of the text fields in txfResults.
	// Hint: Create small helper methods to be used in the mouse click method.
	// TODO

