package gui;


import javafx.application.Application;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.stage.WindowEvent;
import model.YatzyDice;

public class YatzyGui extends Stage {


    public YatzyGui(String name, Stage stage) {
        this.initOwner(stage);
        this.initStyle(StageStyle.UTILITY);
        this.initModality(Modality.APPLICATION_MODAL);

        this.name = name;
        this.setTitle(name + "'s Yatzy game");

        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        this.setScene(scene);
        this.setOnCloseRequest(new EventHandler<WindowEvent>() {
            public void handle(WindowEvent windowEvent) {
                System.exit(0);
            }
        });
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
    //Boolean array to check if a value has been selected
    private boolean[] finished = new boolean[15];
    // Shows the number of times the dice has been rolled.
    private Label lblRolled;

    private Button btnRoll;

    private String name = "Player";

    private boolean playerFinished = false;

    private YatzyDice yatzy = new YatzyDice();

    private int fieldsFinished = 0;


    private void initContent(GridPane pane) {
        pane.setGridLinesVisible(true);
        pane.setPadding(new Insets(10));
        pane.setHgap(10);
        pane.setVgap(10);

        // ---------------------------------------------------------------------

        TextField nameTxt = new TextField();
        pane.add(nameTxt,0,0);
        nameTxt.setMaxWidth(300);
        nameTxt.setMinHeight(50);
        nameTxt.setFont(new Font(50));
        nameTxt.setAlignment(Pos.BASELINE_CENTER);
        nameTxt.setBackground(new Background(new BackgroundFill(null,null,null)));
        nameTxt.setEditable(false);
        nameTxt.selectedTextProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.isEmpty()) nameTxt.deselect();
        });
        nameTxt.setText(name);
        GridPane.setMargin(nameTxt, new Insets(0,0,0,75));


        // ---------------------------------------------------------------------
        GridPane dicePane = new GridPane();
        dicePane.setGridLinesVisible(false);
        pane.add(dicePane, 0, 1);
        dicePane.setPadding(new Insets(20));
        dicePane.setHgap(10);
        dicePane.setVgap(10);
        dicePane.setStyle("-fx-border-color: black");

        // initialize txfValues, chbHolds, btnRoll and lblRolled
        txfValues = new TextField[5];
        for (int i = 0; i < txfValues.length; i++) {
            txfValues[i] = new TextField();
            txfValues[i].setPrefSize(75,75);
            txfValues[i].setEditable(false);
            txfValues[i].setText("" + 0);
            txfValues[i].setFont(new Font(42));
            dicePane.add(txfValues[i], i, 0);
        }

        chbHolds = new CheckBox[5];
        for (int i = 0; i < chbHolds.length; i++) {
            chbHolds[i] = new CheckBox();
            dicePane.add(chbHolds[i], i, 1);
            GridPane.setMargin(chbHolds[i], new Insets(0, 0, 0, 5));
            Label hold = new Label("Hold");
            dicePane.add(hold, i, 1);
            GridPane.setMargin(hold, new Insets(0, 0, 0, 25));
            chbHolds[i].setDisable(true);
        }

        btnRoll = new Button("Roll");
        dicePane.add(btnRoll, 3, 2);
        btnRoll.setMaxWidth(80);
        btnRoll.setMinHeight(35);
        btnRoll.setFont(new Font(15));
        btnRoll.setOnAction(event -> rollAction());
        lblRolled = new Label("Rolled: " + yatzy.getThrowCount());
        dicePane.add(lblRolled, 4, 2);

        // ---------------------------------------------------------------------

        GridPane scorePane = new GridPane();
        pane.add(scorePane, 0, 2);
        scorePane.setGridLinesVisible(false);
        scorePane.setPadding(new Insets(10));
        scorePane.setVgap(10);
        scorePane.setHgap(10);
        scorePane.setStyle("-fx-border-color: black");
        int w = 50; // width of the text fields

        // Initialize labels for results, txfResults,
        // labels and text fields for sums, bonus and total.
        String[] labels = {"1-s", "2-s", "3-s", "4-s", "5-s", "6-s", "One pair", "Two pair", "Three same", "Four same",
                "Full house", "Small straight", "Large straight", "Chance", "Yatzy"};
        scorePane.setGridLinesVisible(false);
        txfResults = new TextField[15];

        for (int i = 0; i < 15; i++) {
            Label label = new Label(labels[i]);
            scorePane.add(label, 0, i);
            txfResults[i] = new TextField();
            txfResults[i].setText("" + 0);
            scorePane.add(txfResults[i], 1, i);
            txfResults[i].setId("" + i);
            txfResults[i].setEditable(false);
            finished[i] = false;
            txfResults[i].setOnMouseClicked(event -> chooseFieldAction(event));
        }

        scorePane.add(new Label("Sum:"), 2, 5);
        scorePane.add(new Label("Sum:"), 2, 14);
        scorePane.add(new Label("Bonus:"), 4,5);
        scorePane.add(new Label("Total:"),4,14);

        txfSumSame = new TextField();
        txfSumOther = new TextField();
        txfBonus = new TextField();
        txfTotal = new TextField();
        scorePane.add(txfSumSame, 3, 5);
        txfSumSame.setText("" + 0);
        txfSumSame.setMaxWidth(50);
        scorePane.add(txfBonus,5,5);
        txfBonus.setText("" + 0);
        txfBonus.setMaxWidth(50);
        scorePane.add(txfTotal,5,14);
        txfTotal.setText("" + 0);
        txfTotal.setMaxWidth(50);
        scorePane.add(txfSumOther, 3, 14);
        txfSumOther.setText("" + 0);
        txfSumOther.setMaxWidth(50);

    }
    // -------------------------------------------------------------------------


    // Create a method for btnRoll's action.
    // Hint: Create small helper methods to be used in the action method.
    public void rollAction() {
        boolean[] holds = getHolds();
        yatzy.throwDice(holds);
        updateValues();
        lblRolled.setText(("Rolled: " + yatzy.getThrowCount()));
        updateResults();

        //Enables hold checkboxes after the first roll
        if(yatzy.getThrowCount() == 1) {
            for(int i = 0; i < chbHolds.length; i++) {
                chbHolds[i].setDisable(false);
            }
        }

        //Disables the roll button after 3 rolls
        if(yatzy.getThrowCount() == 3) {
            btnRoll.setDisable(true);
        }
    }

    //Updates the values of the dice textfields
    private void updateValues() {
        int[] values = yatzy.getValues();
        for (int i = 0; i < 5; i++) {
            txfValues[i].setText("" + values[i]);
        }
    }

    //Returns a boolean array with the checkbox values
    private boolean[] getHolds() {
        boolean[] holds = new boolean[5];
        for (int i = 0; i < 5; i++) {
            if (chbHolds[i].isSelected()) {
                holds[i] = true;
            } else {
                holds[i] = false;
            }
        }
        return holds;
    }

    //Updates the result textfields that have not yet been selected with the possible results from the current roll
    public void updateResults() {
        int[] results = yatzy.getResults();
        for(int i = 0; i < 15; i++) {
            if(!finished[i]) {
                txfResults[i].setText("" + results[i]);
            }
        }
    }

    // -------------------------------------------------------------------------

    // Create a method for mouse click on one of the text fields in txfResults.
    // Hint: Create small helper methods to be used in the mouse click method.
    public void chooseFieldAction(Event event) {
        TextField txt = (TextField) event.getSource();
        int id = Integer.parseInt(txt.getId());
        if(!finished[id] && yatzy.getThrowCount() != 0) {
            int value = yatzy.getResults()[id];
            finished[id] = true;

            txt.setStyle("-fx-control-inner-background: orange;");
            txt.setMouseTransparent(true);

            yatzy.resetThrowCount();
            boolean[] noHolds = {false,false,false,false,false};
            yatzy.throwDice(noHolds);
            updateValues();
            lblRolled.setText(("Rolled: " + yatzy.getThrowCount()));
            btnRoll.setDisable(false);

            updateSumFields(id, value);
            resetDiceFields();
            updateResults();

            updateTotal();
            this.hide();

        }
    }


    //Adds the selected result to the value of the total field
    private void updateTotal() {
        int total = Integer.parseInt(txfSumSame.getText()) + Integer.parseInt(txfSumOther.getText()) +
                Integer.parseInt(txfBonus.getText());
        txfTotal.setText("" + total);
    }

    public int getTotal() {
        return Integer.parseInt(txfTotal.getText());
    }

    //Set all dice fields to 0
    private void resetDiceFields() {
        for(int i = 0; i < txfValues.length; i++) {
            //Set die values to 0
            txfValues[i].setText(txfValues[i].getText());
            //Unselect and disable checkboxes
            chbHolds[i].setSelected(false);

        }
    }

    //Adds the selected result to the value of the corresponding sum field
    private void updateSumFields(int id, int value) {
        if(id < 6) {
            int sum = Integer.parseInt(txfSumSame.getText());
            sum += value;
            txfSumSame.setText("" + sum);

            if(sum >= 63) {
                txfBonus.setText("" + 50);
            }
        }
        else {
            int sum = Integer.parseInt(txfSumOther.getText());
            sum += value;
            txfSumOther.setText("" + sum);
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
