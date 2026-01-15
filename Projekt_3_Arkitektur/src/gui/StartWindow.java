package gui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import controller.Controller;
import model.model.Forestilling;
import model.model.Kunde;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class StartWindow extends Application {


	@Override
	public void start(Stage stage) {
		stage.setTitle("Teater");
		GridPane pane = new GridPane();
		this.initContent(pane);

		Scene scene = new Scene(pane);
		stage.setScene(scene);
		stage.show();
	}

	// -------------------------------------------------------------------------

	private ListView<Forestilling> lvwForestillinger;
	private ListView<Kunde> lvwKunder;
	private TextField txfForestillingNavn, txfStartDato, txfSlutDato, txfKundeNavn, txfKundeMobil;
	private Label lblError;
	private void initContent(GridPane pane) {
		pane.setPadding(new Insets(20));
		pane.setHgap(20);
		pane.setVgap(10);
		pane.setGridLinesVisible(false);
		lblError = new Label();
		pane.add(lblError, 2, 5,2,1);


		Label LblForestilling = new Label("Forestilling");
		pane.add(LblForestilling,0,0);

		lvwForestillinger = new ListView<>();
		lvwForestillinger.getItems().setAll(Controller.getForestillinger());
		lvwForestillinger.setPrefHeight(250);
		lvwForestillinger.setPrefWidth(250);
		pane.add(lvwForestillinger,0,1,2,1);
		//____________________________________________________________________________________________________________


		Label LblKunder = new Label("Kunder");
		pane.add(LblKunder,2,0);
		lvwKunder = new ListView<>();
		lvwKunder.getItems().setAll(Controller.getKunder());
		lvwKunder.setPrefHeight(250);
		lvwKunder.setPrefWidth(250);
		pane.add(lvwKunder, 2, 1,2,1);

		//_____________________________________________________________________________________________________________

		Label lblForretningNavn = new Label("Navn");
		pane.add(lblForretningNavn,0,2);

		txfForestillingNavn = new TextField();
		pane.add(txfForestillingNavn,1,2);

		Label lblStartDato = new Label("Start dato");
		pane.add(lblStartDato,0,3);

		txfStartDato = new TextField();
		pane.add(txfStartDato,1,3);

		Label lblSlutDato = new Label("Slut dato");
		pane.add(lblSlutDato,0,4);

		txfSlutDato = new TextField();
		pane.add(txfSlutDato,1,4);

		Button btnaddForestilling = new Button("Opret forestiiling");
		pane.add(btnaddForestilling, 1, 5);
		btnaddForestilling.setOnAction(event -> opretForestillingAction());

		//___________________________________________________________________________________________________________

		Label lblKundeNavn = new Label("Kunde navn");
		pane.add(lblKundeNavn,2,2);

		txfKundeNavn = new TextField();
		pane.add(txfKundeNavn,3,2);

		Label lblKundeMobil = new Label("Kunde mobil");
		pane.add(lblKundeMobil,2,3);

		txfKundeMobil = new TextField();
		pane.add(txfKundeMobil,3,3);

		Button btnOpretKunde = new Button("Opret kunde");
		pane.add(btnOpretKunde,3,4);
		btnOpretKunde.setOnAction(event -> opretKundeAction());
	}

	private void opretKundeAction() {
		String kundeNavn = txfKundeNavn.getText().trim();
		String kundeMobil = txfKundeMobil.getText().trim();

		if(kundeNavn.isEmpty()) {
			lblError.setText("Kunde navn felt er tomt");
			lblError.setStyle("-fx-text-fill: red");
		}
		else if(kundeMobil.isEmpty()) {
			lblError.setText("Kunde mobil felt er tomt");
			lblError.setStyle("-fx-text-fill: red");
		}
		else if (!kundeMobil.matches("([0-9]+]*)?") || kundeMobil.length() != 8) {
			lblError.setText("Kunde mobil er ikke et 8-cifret tal");
			lblError.setStyle("-fx-text-fill: red");
		}

		else {
			Controller.createKunde(kundeNavn, kundeMobil);
			lvwKunder.getItems().setAll(Controller.getKunder());
			lblError.setStyle("-fx-text-fill: transparent");
		}
	}

	private void opretForestillingAction() {
		String forestillingNavn = txfForestillingNavn.getText().trim();
		String startDatoStr = txfStartDato.getText().trim();
		String slutDatoStr = txfSlutDato.getText().trim();
		DateTimeFormatter datoFormat = DateTimeFormatter.ofPattern("yyyy-dd-MM");

		LocalDate startDato = parseOrNull(startDatoStr, datoFormat);
		LocalDate slutDato = parseOrNull(slutDatoStr, datoFormat);

		if(forestillingNavn.isEmpty()) {
			lblError.setText("Forestilling navn felt er tomt");
			lblError.setStyle("-fx-text-fill: red");
		}
		else if(startDato == null) {
			lblError.setText("Startdato er tom eller forkert format");
			lblError.setStyle("-fx-text-fill: red");
		}
		else if(slutDato == null) {
			lblError.setText("Slutdato er tom eller forkert format");
			lblError.setStyle("-fx-text-fill: red");
		}
		else {
			Controller.createForestilling(forestillingNavn, startDato, slutDato);
			lvwForestillinger.getItems().setAll(Controller.getForestillinger());
			lblError.setStyle("-fx-text-fill: transparent");
		}
	}

	public static LocalDate parseOrNull(String text, DateTimeFormatter fmt) {
		try {
			return LocalDate.parse(text, fmt);
		} catch (DateTimeParseException ex) {
			return null;        // or re‑throw / log, depending on your needs
		}
	}

}
