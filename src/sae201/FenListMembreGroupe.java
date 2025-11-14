package sae201;

import java.io.File;
import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class FenListMembreGroupe extends Stage{
	
	private CtrlListeMembresGroupe ctrl;

	
	public FenListMembreGroupe() throws IOException {
		this.setResizable(false);
		this.setTitle("Liste des Groupes");
		Scene sc = new Scene(creerSceneGraph());	
		this.setScene(sc);
		this.initModality(Modality.APPLICATION_MODAL);

	}

	private Pane creerSceneGraph() throws IOException {
		// Dans l'instruction suivante, indiquer le chemin complet du fichier disponibilites.fxml 
		File f = new File("/Users/gabin/eclipse-workspace/sae201/bin/ListeMembresGroupe.fxml");
		FXMLLoader loader;
		loader = new FXMLLoader(f.toURI().toURL());
		Pane racine = loader.load();
		ctrl = loader.getController();
		return racine;
	}
	
	public void initFenetre(Groupe g){
		ctrl.init(g);
	}
	
	
}
