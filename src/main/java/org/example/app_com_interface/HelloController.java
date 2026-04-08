package org.example.app_com_interface;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    TextField txtUsuario;

    @FXML
    PasswordField txtSenha;

    @FXML
    Button btnLogin;

    @FXML
    Label labelLogin;


    @FXML
    protected void onHelloButtonClick() {
        JavaDAO usuario = new JavaDAO();

        String usuarioDigitado = txtUsuario.getText();
        String senhaDigitada = txtSenha.getText();

       boolean autenticado = usuario.autenticar(usuarioDigitado, senhaDigitada);

       if (autenticado == true){
           labelLogin.setText("Usuário e senha corretos!");
       }
       else {
           labelLogin.setText("Usuário ou senha incorretos!");
       }
    }
}
