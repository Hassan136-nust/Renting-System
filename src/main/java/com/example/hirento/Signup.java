//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.example.hirento;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Signup {
    @FXML
    private VBox nextVBox;
    @FXML
    private ListView<String> list;
    @FXML
    private Button nextButton21;
    @FXML
    private Button loginButton21;
    @FXML
    private Button exitButton21;
    @FXML
    private TextField tf_userid;
    @FXML
    private TextField tf_fname;
    @FXML
    private TextField tf_lname;
    @FXML
    private TextField tf_username;

    public Signup() {
    }

    @FXML
    private void handleNext() {
        String name = this.tf_fname.getText();
        String fname = this.tf_fname.getText();
        String lname = this.tf_lname.getText();
        String username = this.tf_username.getText();
        String userid = this.tf_userid.getText();
        Connection connection = null;
        PreparedStatement createacc = null;

        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/hirento", "root", "seecs@123");
            int x = Integer.parseInt(userid);
            createacc = connection.prepareStatement("insert into useraccounts (full_name,firstname,lastname,username,user_id) values(?,?,?,?,?)");
            createacc.setString(1, name);
            createacc.setString(2, fname);
            createacc.setString(3, lname);
            createacc.setString(4, username);
            createacc.setInt(5, x);
            createacc.executeUpdate();
        } catch (SQLException s) {
            s.printStackTrace();
        }

        try {
            connection.close();
            createacc.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        try {
            FXMLLoader signupLoader = new FXMLLoader(this.getClass().getResource("sugnup2.fxml"));
            Parent signupRoot = (Parent)signupLoader.load();
            Stage newStage = new Stage();
            newStage.setTitle("Sign Up");
            newStage.setScene(new Scene(signupRoot));
            newStage.show();
            Stage currentStage = (Stage)this.nextButton21.getScene().getWindow();
            currentStage.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    @FXML
    private void handleLogin() {
        System.out.println("Login clicked");
    }

    @FXML
    private void handleExit() {
        System.exit(0);
    }
}
