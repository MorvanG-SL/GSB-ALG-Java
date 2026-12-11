package Controleur;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class Utilisateur {

	String idUtilisateur;
	String nom;
	String prenom;
	String login;
	String mdp;
	String adresse;
	int cp;
	String ville;
	LocalDate dateEmbauche;
	String idRole;
	int telFixe;
	int telPortable;
	String mailPro;
	int idRegion;

	public static String roleConnecte = null;

	public Utilisateur(String idUtilisateur, String nom, String prenom, String login, String mdp, String adresse,
			int cp, String ville, LocalDate dateEmbauche, String idRole, int telFixe, int telPortable, String mailPro,
			int idRegion) {
		super();
		this.idUtilisateur = idUtilisateur;
		this.nom = nom;
		this.prenom = prenom;
		this.login = login;
		this.mdp = mdp;
		this.adresse = adresse;
		this.cp = cp;
		this.ville = ville;
		this.dateEmbauche = dateEmbauche;
		this.idRole = idRole;
		this.telFixe = telFixe;
		this.telPortable = telPortable;
		this.mailPro = mailPro;
		this.idRegion = idRegion;
	}

	public String getIdUtilisateur() {
		return idUtilisateur;
	}
	public void setIdUtilisateur(String idUtilisateur) {
		this.idUtilisateur = idUtilisateur;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public String getPrenom() {
		return prenom;
	}
	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}
	public String getLogin() {
		return login;
	}
	public void setLogin(String login) {
		this.login = login;
	}
	public String getMdp() {
		return mdp;
	}
	public void setMdp(String mdp) {
		this.mdp = mdp;
	}
	public String getAdresse() {
		return adresse;
	}
	public void setAdresse(String adresse) {
		this.adresse = adresse;
	}
	public int getCp() {
		return cp;
	}
	public void setCp(int cp) {
		this.cp = cp;
	}
	public String getVille() {
		return ville;
	}
	public void setVille(String ville) {
		this.ville = ville;
	}
	public LocalDate getDateEmbauche() {
		return dateEmbauche;
	}
	public void setDateEmbauche(LocalDate dateEmbauche) {
		this.dateEmbauche = dateEmbauche;
	}
	public String getIdRole() {
		return idRole;
	}
	public void setIdRole(String idRole) {
		this.idRole = idRole;
	}
	public int getTelFixe() {
		return telFixe;
	}
	public void setTelFixe(int telFixe) {
		this.telFixe = telFixe;
	}
	public int getTelPortable() {
		return telPortable;
	}
	public void setTelPortable(int telPortable) {
		this.telPortable = telPortable;
	}
	public String getMailPro() {
		return mailPro;
	}
	public void setMailPro(String mailPro) {
		this.mailPro = mailPro;
	}
	public int getIdRegion() {
		return idRegion;
	}
	public void setIdRegion(int idRegion) {
		this.idRegion = idRegion;
	}
	public static String getRoleConnecte() {
		return roleConnecte;
	}
	public static void setRoleConnecte(String roleConnecte) {
		Utilisateur.roleConnecte = roleConnecte;
	}

	@Override
	public String toString() {
		return "utilisateur [idUtilisateur=" + idUtilisateur + ", nom=" + nom + ", prenom=" + prenom + ", login="
				+ login + ", mdp=" + mdp + ", adresse=" + adresse + ", cp=" + cp + ", ville=" + ville
				+ ", dateEmbauche=" + dateEmbauche + ", idRole=" + idRole + ", telFixe=" + telFixe + ", telPortable="
				+ telPortable + ", mailPro=" + mailPro + ", idRegion=" + idRegion + "]";
	}
}