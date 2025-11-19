package gui;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class VewController {

	@FXML
	private Circle Bola1;

	@FXML
	private double xB;

	@FXML
	private double yB;
	
	@FXML
	public void  VaiParaDireita(ActionEvent e) {
		Bola1.setCenterX(xB += 10);
	}

	@FXML
	public void VaiParaEsquerda(ActionEvent e) {
		Bola1.setCenterX(xB -= 10);
	}

	@FXML
	public void VaiParaCima(ActionEvent e) {
		Bola1.setCenterY(yB -= 10);
	}

	@FXML
	public void VaiParaBaixo(ActionEvent e) {
		Bola1.setCenterY(yB += 10);
	}
	
	@FXML
	private Circle Bola2;

	@FXML
	private double xC;

	@FXML
	private double yC;

	@FXML
	public void VaParaDireita (ActionEvent e) {
		Bola2.setCenterX(xC += 10);
	}
	
	@FXML
	public void VaParaBaixo(ActionEvent e) {
		Bola2.setCenterY(yC += 10);
	}
	
	@FXML
	public void VáParaEsquerda(ActionEvent e) {
		Bola2.setCenterX(xC -= 10);
	}
	
	@FXML
	public void VáParaCima(ActionEvent e) {
		Bola2.setCenterY(yC -= 10);
	}
	
	@FXML
	private Circle Bola3;

	@FXML
	private double xD;

	@FXML
	private double yD;

	@FXML
	public void IrParaDireita (ActionEvent e) {
		Bola3.setCenterX(xD += 10);
	}
	
	@FXML
	public void IrParaBaixo(ActionEvent e) {
		Bola3.setCenterY(yD += 10);
	}
	
	@FXML
	public void IrParaEsquerda(ActionEvent e) {
		Bola3.setCenterX(xD -= 10);
	}
	
	@FXML
	public void IrParaCima(ActionEvent e) {
		Bola3.setCenterY(yD -= 10);
	}
	
	
	@FXML
	private Circle Bola4;

	@FXML
	private double xE;

	@FXML
	private double yE;

	@FXML
	public void ParaDireita (ActionEvent e) {
		Bola4.setCenterX(xE += 10);
	}
	
	@FXML
	public void ParaBaixo(ActionEvent e) {
		Bola4.setCenterY(yE += 10);
	}
	
	@FXML
	public void ParaEsquerda(ActionEvent e) {
		Bola4.setCenterX(xE -= 10);
	}
	
	@FXML
	public void ParaCima(ActionEvent e) {
		Bola4.setCenterY(yE -= 10);
	}
	
	@FXML
	public void switchScene2(ActionEvent e) throws IOException {
		Parent parent = FXMLLoader.load(getClass().getResource("View2.fxml"));
		Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
		Scene scene = new Scene(parent);
		stage.setScene(scene);
		stage.show();
	}
	
	@FXML
	public void switchScene1(ActionEvent e) throws IOException {
		Parent parent = FXMLLoader.load(getClass().getResource("View.fxml"));
		Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
		Scene scene = new Scene(parent);
		stage.setScene(scene);
		stage.show();
	}
	
	@FXML
	public void switchScene3 (ActionEvent e) throws IOException {
		Parent parent = FXMLLoader.load(getClass().getResource("View3.fxml"));
		Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
		Scene scene = new Scene(parent);
		stage.setScene(scene);
		stage.show();
	}
	
	@FXML
	public void switchScene4(ActionEvent e) throws IOException {
		Parent parent = FXMLLoader.load(getClass().getResource("View4.fxml"));
		Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
		Scene scene = new Scene(parent);
		stage.setScene(scene);
		stage.show();
	}
	
}
