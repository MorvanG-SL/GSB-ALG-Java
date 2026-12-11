package Interface;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;
import javax.swing.JSpinner;
import javax.swing.JList;

public class SupprVisiteurView {

	private JFrame frame;
	private JLabel LabelSupprVisiteur;
	private JLabel lblNewLabel_1;
	private JTextField textFieldSaisieNom;
	private JButton btnRechercher;
	private JScrollPane scrollPane;
	private JList listAffichageVisiteur;
	private JButton btnSupprimer;
	private JButton btnRedirectionConsulter;
	private JButton btnRedirectionNvVisiteur;
	private JButton btnRedirectionModifier;
	private JButton btnRedirectionSupprimer;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					SupprVisiteurView window = new SupprVisiteurView();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public SupprVisiteurView() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 640, 472);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		frame.getContentPane().add(getLabelSupprVisiteur());
		frame.getContentPane().add(getLblNewLabel_1());
		frame.getContentPane().add(getTextFieldSaisieNom());
		frame.getContentPane().add(getBtnRechercher());
		frame.getContentPane().add(getScrollPane());
		frame.getContentPane().add(getBtnSupprimer());
		frame.getContentPane().add(getBtnRedirectionConsulter());
		frame.getContentPane().add(getBtnRedirectionNvVisiteur());
		frame.getContentPane().add(getBtnRedirectionModifier());
		frame.getContentPane().add(getBtnRedirectionSupprimer());
	}

	private JLabel getLabelSupprVisiteur() {
		if (LabelSupprVisiteur == null) {
			LabelSupprVisiteur = new JLabel("GSB - Suppression visiteur");
			LabelSupprVisiteur.setBounds(10, 11, 132, 14);
		}
		return LabelSupprVisiteur;
	}
	private JLabel getLblNewLabel_1() {
		if (lblNewLabel_1 == null) {
			lblNewLabel_1 = new JLabel("Identifiant");
			lblNewLabel_1.setBounds(69, 62, 62, 14);
		}
		return lblNewLabel_1;
	}
	private JTextField getTextFieldSaisieNom() {
		if (textFieldSaisieNom == null) {
			textFieldSaisieNom = new JTextField();
			textFieldSaisieNom.setBounds(69, 87, 86, 20);
			textFieldSaisieNom.setColumns(10);
		}
		return textFieldSaisieNom;
	}
	private JButton getBtnRechercher() {
		if (btnRechercher == null) {
			btnRechercher = new JButton("Rechercher");
			btnRechercher.setBounds(194, 58, 89, 23);
		}
		return btnRechercher;
	}
	private JScrollPane getScrollPane() {
		if (scrollPane == null) {
			scrollPane = new JScrollPane();
			scrollPane.setBounds(34, 128, 556, 170);
			scrollPane.setViewportView(getListAffichageVisiteur());
		}
		return scrollPane;
	}
	private JList getListAffichageVisiteur() {
		if (listAffichageVisiteur == null) {
			listAffichageVisiteur = new JList();
		}
		return listAffichageVisiteur;
	}
	private JButton getBtnSupprimer() {
		if (btnSupprimer == null) {
			btnSupprimer = new JButton("Supprimer");
			btnSupprimer.setBounds(525, 335, 89, 23);
		}
		return btnSupprimer;
	}
	private JButton getBtnRedirectionConsulter() {
		if (btnRedirectionConsulter == null) {
			btnRedirectionConsulter = new JButton("Consulter");
			btnRedirectionConsulter.setBounds(34, 399, 89, 23);
		}
		return btnRedirectionConsulter;
	}
	private JButton getBtnRedirectionNvVisiteur() {
		if (btnRedirectionNvVisiteur == null) {
			btnRedirectionNvVisiteur = new JButton("Nouveau visiteur");
			btnRedirectionNvVisiteur.setBounds(166, 399, 132, 23);
		}
		return btnRedirectionNvVisiteur;
	}
	private JButton getBtnRedirectionModifier() {
		if (btnRedirectionModifier == null) {
			btnRedirectionModifier = new JButton("Modifier");
			btnRedirectionModifier.setBounds(347, 399, 89, 23);
		}
		return btnRedirectionModifier;
	}
	private JButton getBtnRedirectionSupprimer() {
		if (btnRedirectionSupprimer == null) {
			btnRedirectionSupprimer = new JButton("Supprimer");
			btnRedirectionSupprimer.setBounds(501, 399, 89, 23);
		}
		return btnRedirectionSupprimer;
	}
}
