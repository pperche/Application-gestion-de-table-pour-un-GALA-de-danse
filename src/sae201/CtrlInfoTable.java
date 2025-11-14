package sae201;

import java.util.Optional;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.IntegerBinding;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;


public class CtrlInfoTable {

    @FXML
    private Label labelNbPers;

    @FXML
    private Button btOk;

    @FXML
    private Label labelNumTable;

    @FXML
    private Button btMvGrp;

    @FXML
    private Button btViderTable;

    @FXML
    private ListView<String> listViewPers;

    @FXML
    private ListView<String> listViewGrp;

    @FXML
    private Button btAddGrp;

    @FXML
    private Label labelTypeTable;
    
    @FXML
    private Label labelNbPersMax;
    
    @FXML
    private Button btAnnuler;

    @FXML
    private Button btDelPers;

    @FXML
    private Button btDelGrp;

    @FXML
    private Button btAddPers;

    @FXML
    private Button btMvPers;


    
//    private final IntegerProperty zero = new SimpleIntegerProperty(0);


    
    
    void afficheNbPers() {
    	System.out.println("Affichage essayer");
        int nbPers = 0;
//    	int indexTemp = Integer.parseInt(labelNumTable.getText()) + (labelTypeTable.getText().equals("Gd") ? 10 : 0);
    	int indexTemp=SessionContext.currentTableIndex;
    	
    	if(indexTemp >0) {
            // Ajouter les personnes individuelles sur la table
            nbPers += Principale.plan.listTables.get(indexTemp-1).listePersonneSurTable.size();

            // Ajouter les membres des groupes sur la table
            for (Groupe groupe : Principale.plan.listTables.get(indexTemp-1).listeGroupeSurTableObjet) {
                if (groupe != null && groupe.membresGroupe != null) {
                    nbPers += groupe.membresGroupe.size();
                }
            }

            // Affichage dans le label
            System.out.println("nombre de personne sur la table" + nbPers);
            labelNbPers.setText(String.valueOf(nbPers));
    	}
    }

    
    @FXML
    void ajouterPers(ActionEvent event) {
    	Alert alert = new Alert(AlertType.ERROR);
//    	int indexTemp = Integer.parseInt(labelNumTable.getText()) + (labelTypeTable.getText().equals("Gd") ? 10 : 0);
    	int indexTemp=SessionContext.currentTableIndex;
    	alert.setTitle("Erreur !");
    	alert.setHeaderText("La table est pleine ");
    	
    	int nbPers = Principale.plan.listTables.get(indexTemp-1).listePersonneSurTable.size();

        for (Groupe groupe : Principale.plan.listTables.get(indexTemp-1).listeGroupeSurTableObjet) {
            if (groupe != null && groupe.membresGroupe != null) {
                nbPers += groupe.membresGroupe.size();
            }
        }
    	
    	if(nbPers < Principale.plan.listTables.get(indexTemp-1).getNbPlacseMax()) {
    		Principale.ouvrireListPersonne();
    		afficheNbPers();
    	}else {
    		alert.showAndWait();
    	}
    	
    }

    
    private Personne getPersonneSelectionnerInfoTable() {
    	Personne personneSelectionnee = null;
        String selected = listViewPers.getSelectionModel().getSelectedItem();
        if (selected != null) {
            for (Personne p : Principale.plan.listeToutesLesPersonnes) {
                if (p.affiche().equals(selected)) {
                    personneSelectionnee = p;
                }
            }
        }
        return personneSelectionnee;
    }

    
    @FXML
    void retirerPers(ActionEvent event) {
        //Remettre dans le plan
    	int indexTemp=SessionContext.currentTableIndex;
        Personne p = getPersonneSelectionnerInfoTable();

        //Retirer de la table
        Principale.plan.listTables.get(indexTemp-1).enleverPersonneTable(p);
        afficheNbPers();
    }
    
    @FXML
    void deplacerPers(ActionEvent event) {
    	// Enlève la personne de la table, ouvre la fenetre de choix de la table et l'ajoute a l'indice créer
    	int indexTemp=SessionContext.currentTableIndex;
    	//Remettre dans le plan
    	String nomDeplacer = listViewPers.getSelectionModel().getSelectedItem();
    	Personne p = getPersonneSelectionnerInfoTable();
    	//Retirer de la table
    	SessionContext.deplacementEnCours=true;

    	Principale.plan.listTables.get(indexTemp-1).enleverPersonneTable(p);
    	Principale.fermerInfoTable();
    	Principale.selectionPersonneDeplacer(nomDeplacer);
    	Principale.deplacerPersPourFen();
    }

    
    
    @FXML
    void ajouterGrp(ActionEvent event) { 
    	int indexTemp=SessionContext.currentTableIndex;

    	Alert alert = new Alert(AlertType.ERROR);
    	alert.setTitle("Erreur !");
    	alert.setHeaderText("La table est pleine ");    		
    	
    	int nbPers = Principale.plan.listTables.get(indexTemp-1).listePersonneSurTable.size();

        // Ajouter les membres des groupes sur la table
        for (Groupe groupe : Principale.plan.listTables.get(indexTemp-1).listeGroupeSurTableObjet) {
            if (groupe != null && groupe.membresGroupe != null) {
                nbPers += groupe.membresGroupe.size();
            }
        }
    	if(nbPers < Principale.plan.listTables.get(indexTemp).getNbPlacseMax()) {
    		Principale.ouvrireListGroupe();
    		afficheNbPers();
    	}else {
    		alert.showAndWait();
    	}
    	
        
    }
    
    private Groupe getGroupeSelectionnerInfoTable() {
    	int indexTemp=SessionContext.currentTableIndex;
        String nomSelectionne = listViewGrp.getSelectionModel().getSelectedItem();
    	for (Groupe elt : Principale.plan.listTables.get(indexTemp-1).listeGroupeSurTableObjet) {
    		System.out.println(elt.affiche());
			if (elt.getNom().equals(nomSelectionne)) {
				return elt;
			}
		}
    	return null;
    }

    @FXML
    void retirerGrp(ActionEvent event) {
    	int indexTemp=SessionContext.currentTableIndex;

        Groupe g = getGroupeSelectionnerInfoTable();
        //Retirer de la table

        //Retirer de la table'
        Principale.plan.listTables.get(indexTemp-1).enleverGroupeDeTablePourAttente(g);

        afficheNbPers();
   }

    @FXML
    void deplacerGrp(ActionEvent event) {
    	int indexTemp=SessionContext.currentTableIndex;

    	// Retirer le groupe de la table et la remettre en attente
    	String nomGroupeDeplacer = listViewGrp.getSelectionModel().getSelectedItem();
    	Groupe g = getGroupeSelectionnerInfoTable();
    	//Retirer de la table
    	
    	//Retirer de la table'
    	Principale.plan.listTables.get(indexTemp-1).enleverGroupeDeTablePourAttente(g);
    	SessionContext.deplacementEnCours=true;
    	Principale.fermerInfoTable();
    	Principale.selectionGroupeDeplacer(nomGroupeDeplacer);
    	Principale.deplacerPersPourFen();
    	
    }

    @FXML
    void viderTable(ActionEvent event) {
    	Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
    	alert.setTitle("Confirmation");
    	alert.setHeaderText("Confirmation pour vider la table !");
    	alert.setContentText("Êtes vous sûr de vouloir vider la table ?");
    	
    	ButtonType boutonOui = new ButtonType("Oui");
    	ButtonType boutonNon = new ButtonType("Non");
    	alert.getButtonTypes().setAll(boutonOui, boutonNon);
    	
    	// Affiche l'alerte et récupère le résultat
    	Optional<ButtonType> result = alert.showAndWait();
    	if(result.isPresent() && result.get() == boutonOui) {
    		Principale.viderTablePrincipale();

    	}
        Principale.actualiserStatutTables();      
    }


    @FXML
    void valider(ActionEvent event) {
    	Principale.fermerInfoTable();
    }
    
    void doubleClicPersonnes(MouseEvent e) {
        if (e.getClickCount() == 2 && e.getButton() == MouseButton.PRIMARY) {
            String selected = listViewPers.getSelectionModel().getSelectedItem();
            if (selected != null) {
            	System.out.println("Selected --->" + selected);
                for (Personne p : Principale.plan.listeToutesLesPersonnes) {
                    if (p.affiche().equals(selected)) {
                    	System.out.println(p.affiche());
                        Principale.ouvrirFichePersonne(p);
                        break;
                    }
                }
            }
        }
    }
    
    void doubleClicGroupes(MouseEvent e) {
        if (e.getClickCount() == 2 && e.getButton() == MouseButton.PRIMARY) {
            String selected = listViewGrp.getSelectionModel().getSelectedItem();
            if (selected != null) {
                for (Groupe g : Principale.plan.listeTousLesGroupes) {
                    if (g.affiche().equals(selected)) {
                        Principale.ouvrirFenMembresDuGroupe(g);
                        break;
                    }
                }
            }
        }
    }

    
	void initTable(int idTable) {
		int indexTableSelectionner = SessionContext.tableSelectionner;
    	System.out.println("numero de la table selectionner" + (indexTableSelectionner));
    	
    	if((indexTableSelectionner) >10) {
    		labelTypeTable.setText("Gd ");
    		labelNumTable.setText(String.valueOf((indexTableSelectionner)-10));
    		labelNbPersMax.setText(String.valueOf(12));
    		
    	}else {
    		labelTypeTable.setText("Pt ");
    		labelNumTable.setText(String.valueOf((indexTableSelectionner)));
    		labelNbPersMax.setText(String.valueOf(6));
    	}  
    	SessionContext.currentTableIndex=idTable;
    	
    	listViewPers.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
    	listViewPers.setItems(Principale.plan.listTables.get(indexTableSelectionner-1).listePersonneSurTable);
    	listViewGrp.setItems(Principale.plan.listTables.get(indexTableSelectionner-1).listeGroupeSurTable);
    	afficheNbPers();

	}

    public void initialize() {    	
    	
    	
    	// Création des tables
		Table tp1 = new Table(1,6);
		Table tp2 = new Table(2,6);
		Table tp3 = new Table(3,6);
		Table tp4 = new Table(4,6);
		Table tp5 = new Table(5,6);
		Table tp6 = new Table(6,6);
		Table tp7 = new Table(7,6);
		Table tp8 = new Table(8,6);
		Table tp9 = new Table(9,6);
		Table tp10 = new Table(10,6);
		Table tg1 = new Table(1,12);
		Table tg2 = new Table(2,12);
		Table tg3 = new Table(3,12);
		Table tg4 = new Table(4,12);
		Table tg5 = new Table(5,12);
		Table tg6 = new Table(6,12);
		Table tg7 = new Table(7,12);
		Table tg8 = new Table(8,12);
		Table tg9 = new Table(9,12);
		Table tg10 = new Table(10,12);
		Table tg11 = new Table(11,12);
		Table tg12 = new Table(12,12);
		Table tg13 = new Table(13,12);
		Table tg14 = new Table(14,12);
		Table tg15 = new Table(15,12);
		Table tg16 = new Table(16,12);
		Table tg17 = new Table(17,12);
		Table tg18 = new Table(18,12);
		Table tg19 = new Table(19,12);
		Table tg20 = new Table(20,12);


		
		// Créer des personnes
		Personne p1 = new Personne("Gabin", "Chevalier", "gabin.chevalier@mail.com", "0100000001");
		Personne p2 = new Personne("Léa", "Martin", "lea.martin@mail.com", "0100000002");
		Personne p3 = new Personne("Lucas", "Durand", "lucas.durand@mail.com", "0100000003");
		Personne p4 = new Personne("Emma", "Petit", "emma.petit@mail.com", "0100000004");
		Personne p5 = new Personne("Louis", "Robert", "louis.robert@mail.com", "0100000005");
		Personne p6 = new Personne("Chloé", "Richard", "chloe.richard@mail.com", "0100000006");
		Personne p7 = new Personne("Nathan", "Dubois", "nathan.dubois@mail.com", "0100000007");
		Personne p8 = new Personne("Manon", "Moreau", "manon.moreau@mail.com", "0100000008");
		Personne p9 = new Personne("Hugo", "Laurent", "hugo.laurent@mail.com", "0100000009");
		Personne p10 = new Personne("Camille", "Simon", "camille.simon@mail.com", "0100000010");

		Personne p11 = new Personne("Enzo", "Michel", "enzo.michel@mail.com", "0100000011");
		Personne p12 = new Personne("Jade", "Lefebvre", "jade.lefebvre@mail.com", "0100000012");
		Personne p13 = new Personne("Tom", "Girard", "tom.girard@mail.com", "0100000013");
		Personne p14 = new Personne("Léna", "Garcia", "lena.garcia@mail.com", "0100000014");
		Personne p15 = new Personne("Mathis", "Lambert", "mathis.lambert@mail.com", "0100000015");
		Personne p16 = new Personne("Sarah", "Bonnet", "sarah.bonnet@mail.com", "0100000016");
		Personne p17 = new Personne("Noé", "François", "noe.francois@mail.com", "0100000017");
		Personne p18 = new Personne("Anna", "Martinez", "anna.martinez@mail.com", "0100000018");
		Personne p19 = new Personne("Paul", "Leclerc", "paul.leclerc@mail.com", "0100000019");
		Personne p20 = new Personne("Clara", "Guerin", "clara.guerin@mail.com", "0100000020");

		Personne p21 = new Personne("Axel", "Perrin", "axel.perrin@mail.com", "0100000021");
		Personne p22 = new Personne("Louise", "Roux", "louise.roux@mail.com", "0100000022");
		Personne p23 = new Personne("Maël", "Garnier", "mael.garnier@mail.com", "0100000023");
		Personne p24 = new Personne("Zoé", "Faure", "zoe.faure@mail.com", "0100000024");
		Personne p25 = new Personne("Ethan", "Renaud", "ethan.renaud@mail.com", "0100000025");
		Personne p26 = new Personne("Alice", "Schmitt", "alice.schmitt@mail.com", "0100000026");
		Personne p27 = new Personne("Théo", "Henry", "theo.henry@mail.com", "0100000027");
		Personne p28 = new Personne("Julie", "Marchand", "julie.marchand@mail.com", "0100000028");
		Personne p29 = new Personne("Gabriel", "Bertrand", "gabriel.bertrand@mail.com", "0100000029");
		Personne p30 = new Personne("Lucie", "Benoit", "lucie.benoit@mail.com", "0100000030");

    	
    	/////////////////////
    	// Créer un groupe //
    	/////////////////////
    		//Groupe 1
		
    	Groupe g1 = new Groupe();
    	Groupe.listDesGroupes.add(g1);
    	Groupe g2 = new Groupe();
      	Groupe g3 = new Groupe();
    	Groupe g4 = new Groupe();
    	Groupe g5 = new Groupe();
    	
    	Principale.plan.listeTousLesGroupes.add(g1);

    	Principale.plan.listeGroupeEnAttente.add(g2.affiche());
    	Principale.plan.listeGroupeAttenteObjet.add(g2);
    	Principale.plan.listeTousLesGroupes.add(g2);

    	Principale.plan.listeGroupeEnAttente.add(g3.affiche());
    	Principale.plan.listeGroupeAttenteObjet.add(g3);
    	Principale.plan.listeTousLesGroupes.add(g3);

    	
    	Principale.plan.listeGroupeEnAttente.add(g4.affiche());
    	Principale.plan.listeGroupeAttenteObjet.add(g4);
    	Principale.plan.listeTousLesGroupes.add(g4);
    	
    	Principale.plan.listeGroupeEnAttente.add(g5.affiche());
    	Principale.plan.listeGroupeAttenteObjet.add(g5);
    	Principale.plan.listeTousLesGroupes.add(g5);
    	
    	// Ajouter g1 et p6 à une table    
    	Principale.plan.listTables.get(0).ajouterGroupeDansTable(g1, 0);
    	Principale.plan.listTables.get(0).ajouterPersonneTable(p6, 0);

    	
    	// Ajouter des personnes dans les groupes
        g1.ajouterPersonneDansGroupe(p1);
        g1.ajouterPersonneDansGroupe(p2);
        
        g2.ajouterPersonneDansGroupe(p3);
        g2.ajouterPersonneDansGroupe(p4);
    	
        g3.ajouterPersonneDansGroupe(p7);
    	
    	g4.ajouterPersonneDansGroupe(p8);
    	g4.ajouterPersonneDansGroupe(p9);
    	g4.ajouterPersonneDansGroupe(p10);
    	g4.ajouterPersonneDansGroupe(p11);
    	
    	g5.ajouterPersonneDansGroupe(p12);
    	g5.ajouterPersonneDansGroupe(p13);
    	g5.ajouterPersonneDansGroupe(p14);
    	g5.ajouterPersonneDansGroupe(p15);
    	g5.ajouterPersonneDansGroupe(p16);
    	g5.ajouterPersonneDansGroupe(p17);
    	g5.ajouterPersonneDansGroupe(p18);
    	g5.ajouterPersonneDansGroupe(p19);
    	g5.ajouterPersonneDansGroupe(p20);
    	g5.ajouterPersonneDansGroupe(p21);
    	g5.ajouterPersonneDansGroupe(p22);
    	
    	// Ajouter au plan (en attente) g2 et p5
    	Principale.plan.ajouterPersonneEnAttente(p5);
    	Principale.plan.ajouterPersonneEnAttente(p8);
    	Principale.plan.ajouterPersonneEnAttente(p9);
    	Principale.plan.ajouterPersonneEnAttente(p10);
    	Principale.plan.ajouterPersonneEnAttente(p11);
    	Principale.plan.ajouterPersonneEnAttente(p12);
    	Principale.plan.ajouterPersonneEnAttente(p13);
    	Principale.plan.ajouterPersonneEnAttente(p14);
    	Principale.plan.ajouterPersonneEnAttente(p15);
    	Principale.plan.ajouterPersonneEnAttente(p16);
    	Principale.plan.ajouterPersonneEnAttente(p17);
    	Principale.plan.ajouterPersonneEnAttente(p18);
    	Principale.plan.ajouterPersonneEnAttente(p19);
    	Principale.plan.ajouterPersonneEnAttente(p20);
    	Principale.plan.ajouterPersonneEnAttente(p21);
    	Principale.plan.ajouterPersonneEnAttente(p22);
    	Principale.plan.ajouterPersonneEnAttente(p23);
    	Principale.plan.ajouterPersonneEnAttente(p24);
    	Principale.plan.ajouterPersonneEnAttente(p25);
    	Principale.plan.ajouterPersonneEnAttente(p26);
    	Principale.plan.ajouterPersonneEnAttente(p27);
    	Principale.plan.ajouterPersonneEnAttente(p28);
    	Principale.plan.ajouterPersonneEnAttente(p29);
    	Principale.plan.ajouterPersonneEnAttente(p30);	


    	//Grisage de bouton
    	btDelGrp.disableProperty().bind(
				Bindings.equal(-1,listViewGrp.getSelectionModel().selectedIndexProperty()));
    	btDelPers.disableProperty().bind(
				Bindings.equal(-1,listViewPers.getSelectionModel().selectedIndexProperty()));
    	btMvGrp.disableProperty().bind(
				Bindings.equal(-1,listViewGrp.getSelectionModel().selectedIndexProperty()));
    	btMvPers.disableProperty().bind(
				Bindings.equal(-1,listViewPers.getSelectionModel().selectedIndexProperty()));
    	
    	// Si il y a personne ça grise le bouton vider
    	IntegerBinding nbPersBinding = Bindings.createIntegerBinding(
    		    () -> Integer.parseInt(labelNbPers.getText()),
    		    labelNbPers.textProperty()
    		);

		btViderTable.disableProperty().bind(nbPersBinding.isEqualTo(0));
		
        listViewPers.setOnMouseClicked(e -> doubleClicPersonnes(e));
        listViewGrp.setOnMouseClicked(e -> doubleClicGroupes(e));    
    }
}
