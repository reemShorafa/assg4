/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author 01
 */
public class SceneBuilder extends Application {


    public static void main(String[] args) {
        
      launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        Parent root =  FXMLLoader.load(getClass().getResource("/view/task.fxml"));
        Scene scene = new Scene(root, 630, 500);
        stage.setTitle("Task Management System");
        stage.setScene(scene);
        stage.show();
    }
    
}
