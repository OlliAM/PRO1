package opgave3_FutureValue;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import javafx.util.converter.IntegerStringConverter;

import java.util.function.UnaryOperator;
import java.util.regex.Pattern;

public class GuiFutureValue extends Application {
    private TextField investmentTxt;
    private TextField yearsTxt;
    private TextField interestTxt;
    private TextField futureValueTxt;

    public void start(Stage stage) {
        stage.setTitle("Gui Demo 1");
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }

    public void initContent(GridPane pane){
        //Make TextFields only take doubles (https://stackoverflow.com/questions/45977390/how-to-force-a-double-input-in-a-textfield-in-javafx)
        Pattern validEditingState = Pattern.compile("-?(([1-9][0-9]*)|0)?(\\.[0-9]*)?");

        UnaryOperator<TextFormatter.Change> filter = c -> {
            String text = c.getControlNewText();
            if (validEditingState.matcher(text).matches()) {
                return c ;
            } else {
                return null ;
            }
        };

        UnaryOperator<TextFormatter.Change> integerFilter = change -> {
            String newText = change.getControlNewText();
            if (newText.matches("-?([0-9]+)?")) {
                return change;
            }
            return null;
        };

        StringConverter<Double> converter = new StringConverter<Double>() {

            @Override
            public Double fromString(String s) {
                if (s.isEmpty() || "-".equals(s) || ".".equals(s) || "-.".equals(s)) {
                    return 0.0 ;
                } else {
                    return Double.valueOf(s);
                }
            }


            @Override
            public String toString(Double d) {
                return d.toString();
            }
        };

        // show or hide grid lines
        pane.setGridLinesVisible(false);

        // set padding of the pane
        pane.setPadding(new Insets(20));
        // set horizontal gap between components
        pane.setHgap(10);
        // set vertical gap between components
        pane.setVgap(10);

        Label investmentLable = new Label("Investment: ");
        pane.add(investmentLable, 0, 0);

        investmentTxt = new TextField();
        investmentTxt.setTextFormatter(new TextFormatter<>(converter, 0.0, filter));
        pane.add(investmentTxt, 1, 0, 1, 1);

        Label yearsLable = new Label("Years: ");
        pane.add(yearsLable, 0, 1);

        yearsTxt = new TextField();
        yearsTxt.setTextFormatter(new TextFormatter<>(new IntegerStringConverter(), 0, integerFilter));
        pane.add(yearsTxt, 1, 1, 1, 1);

        Label inerestLable = new Label("Interest (%): ");
        pane.add(inerestLable, 0, 3);

        interestTxt = new TextField();
        interestTxt.setTextFormatter(new TextFormatter<>(converter, 0.0, filter));
        pane.add(interestTxt, 1, 3, 1, 1);

        Label futureValueLable = new Label("Future value: ");
        pane.add(futureValueLable, 0, 5);

        futureValueTxt = new TextField();
        futureValueTxt.setEditable(false);
        pane.add(futureValueTxt, 1, 5, 1, 1);


        Button btnCalculate = new Button("Calculate");
        pane.add(btnCalculate, 1, 4);
        GridPane.setMargin(btnCalculate, new Insets(10, 10, 10, 40));
        btnCalculate.setOnAction(event -> calcFutureValueAction());

    }

    public void calcFutureValueAction(){
        double investment = Double.parseDouble(investmentTxt.getText());
        double years = Double.parseDouble(yearsTxt.getText());
        double interest = Double.parseDouble(interestTxt.getText()) / 100;
        double futureValue = investment * Math.pow((1+interest), years*12);
        futureValueTxt.setText("" + futureValue);

    }

}
