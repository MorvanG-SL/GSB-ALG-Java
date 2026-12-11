package Interface;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.JButton;

public class LoginView {

	private JFrame frame;
	private JLabel LabelAuthentif;
	private JLabel lblNewLabelConnexion;
	private JTextField textFieldLogin;
	private JLabel lblNewLabelLogin;
	private JLabel lblNewLabelMdp;
	private JTextField textFieldMdp;
	private JButton btnConfirmConnexion;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					LoginView window = new LoginView();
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
	public LoginView() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		frame.getContentPane().add(getLabelAuthentif());
		frame.getContentPane().add(getLblNewLabelConnexion());
		frame.getContentPane().add(getTextFieldLogin());
		frame.getContentPane().add(getLblNewLabelLogin());
		frame.getContentPane().add(getLblNewLabelMdp());
		frame.getContentPane().add(getTextFieldMdp());
		frame.getContentPane().add(getBtnConfirmConnexion());
	}

	private JLabel getLabelAuthentif() {
		if (LabelAuthentif == null) {
			LabelAuthentif = new JLabel("GSB - Authentification");
			LabelAuthentif.setBounds(10, 11, 150, 14);
		}
		return LabelAuthentif;
	}
	private JLabel getLblNewLabelConnexion() {
		if (lblNewLabelConnexion == null) {
			lblNewLabelConnexion = new JLabel("Connexion");
			lblNewLabelConnexion.setBounds(177, 37, 66, 14);
		}
		return lblNewLabelConnexion;
	}
	private JTextField getTextFieldLogin() {
		if (textFieldLogin == null) {
			textFieldLogin = new JTextField();
			textFieldLogin.setBounds(164, 84, 86, 20);
			textFieldLogin.setColumns(10);
		}
		return textFieldLogin;
	}
	private JLabel getLblNewLabelLogin() {
		if (lblNewLabelLogin == null) {
			lblNewLabelLogin = new JLabel("Login");
			lblNewLabelLogin.setHorizontalAlignment(SwingConstants.CENTER);
			lblNewLabelLogin.setBounds(173, 59, 57, 14);
		}
		return lblNewLabelLogin;
	}
	private JLabel getLblNewLabelMdp() {
		if (lblNewLabelMdp == null) {
			lblNewLabelMdp = new JLabel("Mot de passe");
			lblNewLabelMdp.setHorizontalAlignment(SwingConstants.CENTER);
			lblNewLabelMdp.setBounds(164, 119, 86, 14);
		}
		return lblNewLabelMdp;
	}
	private JTextField getTextFieldMdp() {
		if (textFieldMdp == null) {
			textFieldMdp = new JTextField();
			textFieldMdp.setColumns(10);
			textFieldMdp.setBounds(164, 144, 86, 20);
		}
		return textFieldMdp;
	}
	private JButton getBtnConfirmConnexion() {
		if (btnConfirmConnexion == null) {
			btnConfirmConnexion = new JButton("Se connecter");
			btnConfirmConnexion.setBounds(153, 185, 106, 23);
		}
		return btnConfirmConnexion;
	}
}
