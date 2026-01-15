package gui;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import controller.Controller;
import model.model.Forestilling;
import model.model.Plads;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class PladsWindow extends Stage {

    // ────────────────── configuration ──────────────────
    private static final int ROWS = 15;
    private static final int COLS = 20;
    private static final int CELL_SIZE = 25;

    // ────────────────── domain ──────────────────
    private Forestilling forestilling; // <‑‑ supply this
    private final Map<String, Plads> pladsByKey = new HashMap<>();

    // GUI bits we need to access later
    private final Map<TextArea, Border> normalBorders = new HashMap<>();
    private final Set<TextArea> selected = new HashSet<>();
    private ComboBox<LocalDate> dateBox;
    private GridPane grid;

    // ────────────────── JavaFX entry point ──────────────────
    public PladsWindow(String title, Forestilling forestilling) {
        this.forestilling = forestilling;
        loadPladser();

        BorderPane root = new BorderPane();
        root.setPadding(new Insets(10));

        root.setTop(buildTopBar());
        root.setCenter(buildGrid());

        Button bookBtn = new Button("Bestil pladser");
        root.setBottom(bookBtn);
        BorderPane.setAlignment(bookBtn, Pos.CENTER);
        BorderPane.setMargin(bookBtn, new Insets(10));

        bookBtn.setOnAction(e -> handleBooking());

        updateColours();                // initial colour pass

        Scene scene = new Scene(root);
        this.setTitle(title);
        this.setScene(scene);
        this.show();
    }

    // ─────────── build UI parts ───────────
    private HBox buildTopBar() {
        Label lbl = new Label("Dato:");
        dateBox = new ComboBox<>();
        dateBox.getItems().addAll(getAllDates());
        dateBox.getSelectionModel().selectFirst();
        dateBox.valueProperty().addListener((obs, o, n) -> updateColours());

        HBox hb = new HBox(10, lbl, dateBox);
        hb.setAlignment(Pos.CENTER_LEFT);
        return hb;
    }

    private GridPane buildGrid() {
        grid = new GridPane();
        grid.setHgap(1);
        grid.setVgap(1);
        grid.setPadding(new Insets(5));

        for (int r = 1; r <= ROWS; r++) {
            for (int c = 1; c <= COLS; c++) {
                TextArea cell = createCell(r, c);
                grid.add(cell, c - 1, r - 1); // 0‑based col/row for GridPane
            }
        }
        return grid;
    }

    private TextArea createCell(int row, int col) {
        TextArea ta = new TextArea();
        ta.setPrefSize(CELL_SIZE, CELL_SIZE);
        ta.setWrapText(false);
        ta.setEditable(false);

        String key = row + ":" + col;
        Plads plads = pladsByKey.get(key);
        ta.setUserData(plads);          // <‑‑ store reference for later

        // remember normal border
        Border border = new Border(new BorderStroke(Color.BLACK,
                BorderStrokeStyle.SOLID, CornerRadii.EMPTY, BorderWidths.DEFAULT));
        ta.setBorder(border);
        normalBorders.put(ta, border);

        ta.setOnMouseClicked(e -> toggleSelection(ta));

        return ta;
    }

    // ─────────── behaviour ───────────
    private void updateColours() {
        LocalDate dato = dateBox.getValue();

        for (javafx.scene.Node n : grid.getChildren()) {
            if (!(n instanceof TextArea ta)) continue;

            Plads p = (Plads) ta.getUserData();
            if (!forestilling.erPladsLedig(p.getRække(), p.getNr(), dato)) {
                ta.setStyle("-fx-control-inner-background: grey;");
            } else {
                switch (p.getPris()) {
                    case 400 -> ta.setStyle("-fx-control-inner-background: deepskyblue;");
                    case 450 -> ta.setStyle("-fx-control-inner-background: lightgreen;");
                    case 500 -> ta.setStyle("-fx-control-inner-background: yellow;");
                    default -> ta.setStyle("-fx-control-inner-background: lightgrey;");
                }
            }
        }
        // clear selections when date changes
        selected.forEach(s -> s.setBorder(normalBorders.get(s)));
        selected.clear();
    }

    private void toggleSelection(TextArea ta) {
        if (selected.contains(ta)) {
            ta.setBorder(normalBorders.get(ta));
            selected.remove(ta);
        } else {
            ta.setBorder(new Border(new BorderStroke(Color.BLACK,
                    BorderStrokeStyle.SOLID, CornerRadii.EMPTY, new BorderWidths(3))));
            selected.add(ta);
        }
    }

    private void handleBooking() {
        if (selected.isEmpty()) {
            new Alert(Alert.AlertType.INFORMATION, "Ingen pladser valgt").showAndWait();
            return;
        }
        List<Plads> booked = selected.stream()
                .map(t -> (Plads) t.getUserData())
                .collect(Collectors.toList());
        // TODO call controller to book them …
        new Alert(Alert.AlertType.INFORMATION,
                "Booket " + booked.size() + " pladser").showAndWait();
        selected.forEach(t -> t.setBorder(normalBorders.get(t)));
        selected.clear();
        updateColours();      // refresh occupied seats
    }

    // ─────────── helpers ───────────
    private List<LocalDate> getAllDates() {
        LocalDate start = forestilling.getStartDato();
        LocalDate end = forestilling.getSlutDato();

        List<LocalDate> list = new ArrayList<>();
        for (LocalDate d = start; !d.isAfter(end); d = d.plusDays(1))
            list.add(d);
        return list;
    }

    private void loadPladser() {
        for (Plads p : Controller.getPladser()) {
            String key = p.getRække() + ":" + p.getNr();
            pladsByKey.put(key, p);
        }
    }
}
