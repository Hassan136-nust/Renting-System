//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.example.hirento;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class Signup2 {
    @FXML
    private VBox nextVBox2;
    @FXML
    private ListView<String> list;
    @FXML
    private Button nextButton2;
    @FXML
    private Button loginButton2;
    @FXML
    private Button exitButton2;
    @FXML
    private TextField tf_password;
    @FXML
    private TextField tf_email;

    public Signup2() {
    }

    @FXML
    public void intitialize() {
        this.list.getItems().addAll(new String[]{"Customer", "Renter", "Worker"});
        this.list.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
    }

    @FXML
    private void handleNext() {
        String password = this.tf_password.getText();
        String email = this.tf_email.getText();
        Connection connection = null;
        PreparedStatement entermore = null;

        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/hirento", "root", "seecs@123");
            entermore = connection.prepareStatement("update  useraccounts  set email=? , password=? where email is null");
            entermore.setString(1, email);
            entermore.setString(2, password);
            entermore.executeUpdate();
        } catch (SQLException s) {
            s.printStackTrace();
        }

        try {
            connection.close();
            entermore.close();
        } catch (SQLException s) {
            s.printStackTrace();
        }

    }
}
