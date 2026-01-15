package gui;

import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.control.TextInputDialog;
import javafx.util.converter.IntegerStringConverter;

import java.util.function.UnaryOperator;

public class IntegerInputDialog extends TextInputDialog {
    public IntegerInputDialog() {
        TextField editor = super.getEditor();
        UnaryOperator<TextFormatter.Change> integerFilter = change -> {
            String newText = change.getControlNewText();
            if (newText.matches("([0-9]+]*)?")) {
                return change;
            }
            return null;
        };

        editor.setTextFormatter(new TextFormatter<>(new IntegerStringConverter(), 1, integerFilter));
    }
}
