import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.geometry.Insets;

public class GeradorDeSenhasGUI extends Application {
	
	private static final String CARACTERES = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!@#$%^&*()_+[]<>?;'";

	@Override
	public void start(Stage palco) {

		palco.setTitle("Gerador de Senhas");

		Label labelTamanhoSenha = new Label("Tamanho da Senha:");
		TextField campoTamanhoSenha = new TextField();
		campoTamanhoSenha.setText("8"); // Sugestão de tamanho de senha
		Label labelSenhaGerada = new Label("Senha gerada:");
		TextField campoSenhaGerada = new TextField();
		campoSenhaGerada.setEditable(false);
		campoSenhaGerada.setStyle("-fx-text-fill: cyan; -fx-background-color: black;");

		Button botaoGerar = new Button("Gerar Senha");
		botaoGerar.setOnAction(e -> {
			int tamanhoSenha = Integer.parseInt(campoTamanhoSenha.getText());
			String senha = GeradorDeSenhas.gerarSenha(tamanhoSenha);
			campoSenhaGerada.setText(senha);
		});

		VBox vBox = new VBox(labelTamanhoSenha, campoTamanhoSenha, botaoGerar, labelSenhaGerada, campoSenhaGerada);
		vBox.setSpacing(10);
		vBox.setPadding(new Insets(10));
		Scene cena = new Scene(vBox, 300, 200);
		palco.setScene(cena);
		palco.show();
	}


	public static void main(String[] args) {

		launch(args);
	}
}

/*
--Melhorias opcionais--
campoSenhaGerada.setStyle("-fx-text-fill: cyan; -fx-background-color: black;");
vBox.setSpacing(10); // Espaçamento entre os componentes
vBox.setPadding(new Insets(10)); // Espaçamento de 10 pixels entre as bordas

import javafx.geometry.Insets; 

 */