package Interface;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.BorderLayout;
import javax.swing.JTextField;
import javax.swing.JButton;

public class AjoutVisiteurView {

	private JFrame frame;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JLabel lblNewLabel_1_1;
	private JLabel lblNewLabel_1_2;
	private JLabel lblNewLabel_1_3;
	private JLabel lblNewLabel_1_4;
	private JLabel lblNewLabel_1_5;
	private JTextField textFieldNom;
	private JTextField textFieldPrenom;
	private JTextField textFieldDateEmbauche;
	private JTextField textFieldRegion;
	private JTextField textFieldAdresse;
	private JTextField textFieldTel;
	private JButton btnEffacerChamps;
	private JButton btnEnregistrer;
	private JButton btnRedirectionConsulter;
	private JButton btnRedirectionAjoutVisiteur;
	private JButton btnRedirectionModif;
	private JButton btnRedirectionSuppr;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AjoutVisiteurView window = new AjoutVisiteurView();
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
	public AjoutVisiteurView() {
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
		frame.getContentPane().add(getLblNewLabel());
		frame.getContentPane().add(getLblNewLabel_1());
		frame.getContentPane().add(getLblNewLabel_1_1());
		frame.getContentPane().add(getLblNewLabel_1_2());
		frame.getContentPane().add(getLblNewLabel_1_3());
		frame.getContentPane().add(getLblNewLabel_1_4());
		frame.getContentPane().add(getLblNewLabel_1_5());
		frame.getContentPane().add(getTextFieldNom());
		frame.getContentPane().add(getTextFieldPrenom());
		frame.getContentPane().add(getTextFieldDateEmbauche());
		frame.getContentPane().add(getTextFieldRegion());
		frame.getContentPane().add(getTextFieldAdresse());
		frame.getContentPane().add(getTextFieldTel());
		frame.getContentPane().add(getBtnEffacerChamps());
		frame.getContentPane().add(getBtnEnregistrer());
		frame.getContentPane().add(getBtnRedirectionConsulter());
		frame.getContentPane().add(getBtnRedirectionAjoutVisiteur());
		frame.getContentPane().add(getBtnRedirectionModif());
		frame.getContentPane().add(getBtnRedirectionSuppr());
	}

	private JLabel getLblNewLabel() {
		if (lblNewLabel == null) {
			lblNewLabel = new JLabel("GSB - Ajouter un visiteur");
			lblNewLabel.setBounds(10, 11, 190, 14);
		}
		return lblNewLabel;
	}
	private JLabel getLblNewLabel_1() {
		if (lblNewLabel_1 == null) {
			lblNewLabel_1 = new JLabel("Nom");
			lblNewLabel_1.setBounds(116, 57, 46, 14);
		}
		return lblNewLabel_1;
	}
	private JLabel getLblNewLabel_1_1() {
		if (lblNewLabel_1_1 == null) {
			lblNewLabel_1_1 = new JLabel("Prenom");
			lblNewLabel_1_1.setBounds(383, 57, 46, 14);
		}
		return lblNewLabel_1_1;
	}
	private JLabel getLblNewLabel_1_2() {
		if (lblNewLabel_1_2 == null) {
			lblNewLabel_1_2 = new JLabel("Date d'embauche");
			lblNewLabel_1_2.setBounds(116, 136, 84, 14);
		}
		return lblNewLabel_1_2;
	}
	private JLabel getLblNewLabel_1_3() {
		if (lblNewLabel_1_3 == null) {
			lblNewLabel_1_3 = new JLabel("Région");
			lblNewLabel_1_3.setBounds(383, 136, 46, 14);
		}
		return lblNewLabel_1_3;
	}
	private JLabel getLblNewLabel_1_4() {
		if (lblNewLabel_1_4 == null) {
			lblNewLabel_1_4 = new JLabel("Adresse");
			lblNewLabel_1_4.setBounds(116, 218, 46, 14);
		}
		return lblNewLabel_1_4;
	}
	private JLabel getLblNewLabel_1_5() {
		if (lblNewLabel_1_5 == null) {
			lblNewLabel_1_5 = new JLabel("Téléphone");
			lblNewLabel_1_5.setBounds(383, 218, 65, 14);
		}
		return lblNewLabel_1_5;
	}
	private JTextField getTextFieldNom() {
		if (textFieldNom == null) {
			textFieldNom = new JTextField();
			textFieldNom.setBounds(114, 82, 86, 20);
			textFieldNom.setColumns(10);
		}
		return textFieldNom;
	}
	private JTextField getTextFieldPrenom() {
		if (textFieldPrenom == null) {
			textFieldPrenom = new JTextField();
			textFieldPrenom.setColumns(10);
			textFieldPrenom.setBounds(383, 82, 86, 20);
		}
		return textFieldPrenom;
	}
	private JTextField getTextFieldDateEmbauche() {
		if (textFieldDateEmbauche == null) {
			textFieldDateEmbauche = new JTextField();
			textFieldDateEmbauche.setColumns(10);
			textFieldDateEmbauche.setBounds(116, 161, 86, 20);
		}
		return textFieldDateEmbauche;
	}
	private JTextField getTextFieldRegion() {
		if (textFieldRegion == null) {
			textFieldRegion = new JTextField();
			textFieldRegion.setColumns(10);
			textFieldRegion.setBounds(383, 161, 86, 20);
		}
		return textFieldRegion;
	}
	private JTextField getTextFieldAdresse() {
		if (textFieldAdresse == null) {
			textFieldAdresse = new JTextField();
			textFieldAdresse.setColumns(10);
			textFieldAdresse.setBounds(116, 243, 86, 20);
		}
		return textFieldAdresse;
	}
	private JTextField getTextFieldTel() {
		if (textFieldTel == null) {
			textFieldTel = new JTextField();
			textFieldTel.setColumns(10);
			textFieldTel.setBounds(383, 243, 86, 20);
		}
		return textFieldTel;
	}
	private JButton getBtnEffacerChamps() {
		if (btnEffacerChamps == null) {
			btnEffacerChamps = new JButton("Effacer");
			btnEffacerChamps.setBounds(383, 355, 89, 23);
		}
		return btnEffacerChamps;
	}
	private JButton getBtnEnregistrer() {
		if (btnEnregistrer == null) {
			btnEnregistrer = new JButton("Enregistrer");
			btnEnregistrer.setBounds(486, 355, 89, 23);
		}
		return btnEnregistrer;
	}
	private JButton getBtnRedirectionConsulter() {
		if (btnRedirectionConsulter == null) {
			btnRedirectionConsulter = new JButton("Consulter");
			btnRedirectionConsulter.setBounds(10, 399, 89, 23);
		}
		return btnRedirectionConsulter;
	}
	private JButton getBtnRedirectionAjoutVisiteur() {
		if (btnRedirectionAjoutVisiteur == null) {
			btnRedirectionAjoutVisiteur = new JButton("Ajouter visiteur");
			btnRedirectionAjoutVisiteur.setBounds(136, 399, 127, 23);
		}
		return btnRedirectionAjoutVisiteur;
	}
	private JButton getBtnRedirectionModif() {
		if (btnRedirectionModif == null) {
			btnRedirectionModif = new JButton("Modifier");
			btnRedirectionModif.setBounds(303, 399, 89, 23);
		}
		return btnRedirectionModif;
	}
	private JButton getBtnRedirectionSuppr() {
		if (btnRedirectionSuppr == null) {
			btnRedirectionSuppr = new JButton("Supprimer");
			btnRedirectionSuppr.setBounds(458, 399, 89, 23);
		}
		return btnRedirectionSuppr;
	}
}
