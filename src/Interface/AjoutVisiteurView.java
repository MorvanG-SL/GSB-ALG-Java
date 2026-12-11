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
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;
	private JTextField textField_4;
	private JTextField textField_5;
	private JButton btnNewButton;
	private JButton btnEnregistrer;
	private JButton btnNewButton_1;
	private JButton btnNewButton_1_1;
	private JButton btnNewButton_1_2;
	private JButton btnNewButton_1_3;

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
		frame.getContentPane().add(getTextField());
		frame.getContentPane().add(getTextField_1());
		frame.getContentPane().add(getTextField_2());
		frame.getContentPane().add(getTextField_3());
		frame.getContentPane().add(getTextField_4());
		frame.getContentPane().add(getTextField_5());
		frame.getContentPane().add(getBtnNewButton());
		frame.getContentPane().add(getBtnEnregistrer());
		frame.getContentPane().add(getBtnNewButton_1());
		frame.getContentPane().add(getBtnNewButton_1_1());
		frame.getContentPane().add(getBtnNewButton_1_2());
		frame.getContentPane().add(getBtnNewButton_1_3());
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
	private JTextField getTextField() {
		if (textField == null) {
			textField = new JTextField();
			textField.setBounds(114, 82, 86, 20);
			textField.setColumns(10);
		}
		return textField;
	}
	private JTextField getTextField_1() {
		if (textField_1 == null) {
			textField_1 = new JTextField();
			textField_1.setColumns(10);
			textField_1.setBounds(383, 82, 86, 20);
		}
		return textField_1;
	}
	private JTextField getTextField_2() {
		if (textField_2 == null) {
			textField_2 = new JTextField();
			textField_2.setColumns(10);
			textField_2.setBounds(116, 161, 86, 20);
		}
		return textField_2;
	}
	private JTextField getTextField_3() {
		if (textField_3 == null) {
			textField_3 = new JTextField();
			textField_3.setColumns(10);
			textField_3.setBounds(383, 161, 86, 20);
		}
		return textField_3;
	}
	private JTextField getTextField_4() {
		if (textField_4 == null) {
			textField_4 = new JTextField();
			textField_4.setColumns(10);
			textField_4.setBounds(116, 243, 86, 20);
		}
		return textField_4;
	}
	private JTextField getTextField_5() {
		if (textField_5 == null) {
			textField_5 = new JTextField();
			textField_5.setColumns(10);
			textField_5.setBounds(383, 243, 86, 20);
		}
		return textField_5;
	}
	private JButton getBtnNewButton() {
		if (btnNewButton == null) {
			btnNewButton = new JButton("Effacer");
			btnNewButton.setBounds(383, 355, 89, 23);
		}
		return btnNewButton;
	}
	private JButton getBtnEnregistrer() {
		if (btnEnregistrer == null) {
			btnEnregistrer = new JButton("Enregistrer");
			btnEnregistrer.setBounds(486, 355, 89, 23);
		}
		return btnEnregistrer;
	}
	private JButton getBtnNewButton_1() {
		if (btnNewButton_1 == null) {
			btnNewButton_1 = new JButton("Consulter");
			btnNewButton_1.setBounds(10, 399, 89, 23);
		}
		return btnNewButton_1;
	}
	private JButton getBtnNewButton_1_1() {
		if (btnNewButton_1_1 == null) {
			btnNewButton_1_1 = new JButton("Ajouter visiteur");
			btnNewButton_1_1.setBounds(151, 399, 89, 23);
		}
		return btnNewButton_1_1;
	}
	private JButton getBtnNewButton_1_2() {
		if (btnNewButton_1_2 == null) {
			btnNewButton_1_2 = new JButton("Modifier");
			btnNewButton_1_2.setBounds(303, 399, 89, 23);
		}
		return btnNewButton_1_2;
	}
	private JButton getBtnNewButton_1_3() {
		if (btnNewButton_1_3 == null) {
			btnNewButton_1_3 = new JButton("Supprimer");
			btnNewButton_1_3.setBounds(458, 399, 89, 23);
		}
		return btnNewButton_1_3;
	}
}
