package gui;

import javafx.application.Application;
import javafx.beans.value.ChangeListener;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import controller.Controller;
import model.model.Deltagelse;
import model.model.DeltagerStatus;
import model.model.Fag;
import model.model.Lektion;

public class StartWindow extends Application {


	@Override
	public void start(Stage stage) {
		stage.setTitle("Fraværssystem");
		GridPane pane = new GridPane();
		this.initContent(pane);

		Scene scene = new Scene(pane);
		stage.setScene(scene);
		stage.show();
	}

	// -------------------------------------------------------------------------

	private ListView<Fag> lvwFag;
	private ListView<Lektion> lvwLektioner;
	private ListView<Deltagelse> lvwDeltagelser;
	private ToggleGroup group = new ToggleGroup();

	public void initContent(GridPane pane) {
		pane.setPadding(new Insets(20));
		pane.setHgap(20);
		pane.setVgap(10);
		pane.setGridLinesVisible(false);

		Label lblFag = new Label("Fag");
		pane.add(lblFag,0,0);

		lvwFag = new ListView<>();
		pane.add(lvwFag,0,1,1,6);
		lvwFag.getItems().setAll(Controller.getFagListe());
		ChangeListener<Fag> listenerFag = (ov, o, n) -> this.fagSelectionChanged();
		lvwFag.getSelectionModel().selectedItemProperty().addListener(listenerFag);

		Label lblLektion = new Label("Lektion");
		pane.add(lblLektion,1,0);

		lvwLektioner = new ListView<>();
		pane.add(lvwLektioner,1,1,1,6);
		ChangeListener<Lektion> listenerLektioner = (ov, o, n) -> this.lektionSelectionChanged();
		lvwLektioner.getSelectionModel().selectedItemProperty().addListener(listenerLektioner);

		Label lblDeltagelser = new Label("Deltagelser");
		pane.add(lblDeltagelser,2,0);

		lvwDeltagelser = new ListView<>();
		pane.add(lvwDeltagelser,2,1,1,6);

		Label lblStatus = new Label("Status");
		pane.add(lblStatus,3,0);


		RadioButton rbTilstede = new RadioButton("Tilstede");
		rbTilstede.setToggleGroup(group);
		pane.add(rbTilstede,3,1);
		rbTilstede.setAlignment(Pos.TOP_CENTER);
		rbTilstede.setUserData(DeltagerStatus.TILSTEDE);

		RadioButton rbFravær = new RadioButton("Fravær");
		rbFravær.setToggleGroup(group);
		pane.add(rbFravær,3,2);
		rbFravær.setAlignment(Pos.TOP_CENTER);
		rbFravær.setUserData(DeltagerStatus.FRAVÆR);

		RadioButton rbSyg = new RadioButton("Syg");
		rbSyg.setToggleGroup(group);
		pane.add(rbSyg,3,3);
		rbSyg.setAlignment(Pos.TOP_CENTER);
		rbSyg.setUserData(DeltagerStatus.SYG);

		RadioButton rbAfbud = new RadioButton("Afbud");
		rbAfbud.setToggleGroup(group);
		pane.add(rbAfbud,3,4);
		rbAfbud.setAlignment(Pos.TOP_CENTER);
		rbAfbud.setUserData(DeltagerStatus.AFBUD);

		Button btnFravær = new Button("Fravær");
		pane.add(btnFravær,3,5);
		btnFravær.setOnAction(e -> fraværAction());
	}

	private void fraværAction() {
		Deltagelse deltagelse = lvwDeltagelser.getSelectionModel().getSelectedItem();
		RadioButton rb = (RadioButton) group.getSelectedToggle();
		if(deltagelse != null && rb != null) {
			deltagelse.setRegistreret(true);
			deltagelse.setStatus((DeltagerStatus) rb.getUserData());
			lektionSelectionChanged();
		}
	}

	private void fagSelectionChanged() {
		Fag selectedFag = lvwFag.getSelectionModel().getSelectedItem();
		lvwLektioner.getItems().setAll(selectedFag.getLektioner());
	}

	private void lektionSelectionChanged() {
		Lektion selectedLektion = lvwLektioner.getSelectionModel().getSelectedItem();
		lvwDeltagelser.getItems().setAll(selectedLektion.getDeltagelser());
	}

}
