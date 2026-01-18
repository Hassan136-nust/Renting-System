//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.example.hirento;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Login {
    @FXML
    private TextField usernameField;
    @FXML
    private TextField passwordField;
    @FXML
    private Button loginButton;
    @FXML
    private Button signUpButton;
    @FXML
    private Button exitButton;
    @FXML
    private VBox mainVBox;

    public Login() {
    }

    @FXML
    public void initialize() {
        this.applyHoverEffect(this.usernameField);
        this.applyHoverEffect(this.passwordField);
        this.applyHoverEffect(this.loginButton);
        this.applyHoverEffect(this.signUpButton);
        this.applyHoverEffect(this.exitButton);
        this.applyHoverEffect(this.mainVBox);
        this.usernameField.clear();
        this.passwordField.clear();
        this.usernameField.requestFocus();
    }

    @FXML
    public void handleLogin(ActionEvent event) throws Exception {
        String username = this.usernameField.getText();
        String password = this.passwordField.getText();
        Connection connection = null;
        PreparedStatement checkifuserexists = null;
        ResultSet resultset = null;

        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/hirento", "root", "seecs@123");
            checkifuserexists = connection.prepareStatement("Select * from useraccounts where username=? and password=?");
            checkifuserexists.setString(1, username);
            checkifuserexists.setString(2, password);
            resultset = checkifuserexists.executeQuery();
            if (resultset.isBeforeFirst()) {
                System.out.println("You have logged in successfully");
                Parent root = (Parent)FXMLLoader.load(this.getClass().getResource("customerpanel.fxml"));
                Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
                Scene scene = new Scene(root);
                stage.setScene(scene);
                stage.show();
            } else {
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Login Error");
                alert.setHeaderText("Invalid Credentials");
                alert.setContentText("The username or password you entered is incorrect.");
                alert.showAndWait();
            }
        } catch (SQLException s) {
            s.printStackTrace();
        }

        connection.close();
        checkifuserexists.close();
        resultset.close();
    }

    @FXML
    public void handleSignUp(ActionEvent event) throws Exception {
        try {
            FXMLLoader signupLoader = new FXMLLoader(this.getClass().getResource("signup.fxml"));
            Parent signupRoot = (Parent)signupLoader.load();
            Scene scene = new Scene(signupRoot);
            Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Sign Up");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    @FXML
    public void handleExit() {
        Stage stage = (Stage)this.exitButton.getScene().getWindow();
        stage.close();
    }

    private void openDashboard() {
        try {
            FXMLLoader dashboardLoader = new FXMLLoader(this.getClass().getResource("logo.fxml"));
            Parent dashboardRoot = (Parent)dashboardLoader.load();
            Stage currentStage = (Stage)this.loginButton.getScene().getWindow();
            currentStage.setTitle("Dashboard");
            currentStage.setScene(new Scene(dashboardRoot));
            currentStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    private void applyHoverEffect(Node node) {
        node.setOnMouseEntered((e) -> {
            node.setScaleX(1.1);
            node.setScaleY(1.1);
        });
        node.setOnMouseExited((e) -> {
            node.setScaleX((double)1.0F);
            node.setScaleY((double)1.0F);
        });
    }
}
