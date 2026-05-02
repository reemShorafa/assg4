/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controllers;

import models.Task;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckMenuItem;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.RadioMenuItem;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author 01
 */
public class TaskController implements Initializable {

    @FXML
    private ToggleGroup tg1;
    @FXML
    private ToggleGroup tg2;
    @FXML
    private Button reemTasks;
    @FXML
    private Button first4;
    @FXML
    private Button startA;
    @FXML
    private Button highest;
    @FXML
    private Button openClose;
    @FXML
    private Button reemTasksCount;
    @FXML
    private Label result;
    @FXML
    private TextField titleTF;
    @FXML
    private ComboBox<String> statusCB;
    @FXML
    private TextField nameTF;
    @FXML
    private Button saveBtn;
    @FXML
    private DatePicker datePacker;
    @FXML
    private ListView<Task> listView;
    @FXML
    private Label total;
    @FXML
    private AnchorPane root ;
    private String fontFamily = "System";
    private int fontSize = 14;
    private String fontWeight = "normal";
    private String fontStyle = "normal";
    
    @FXML
    private MenuItem exit;
    @FXML
    private RadioMenuItem fs1;
    @FXML
    private RadioMenuItem fs2;
    @FXML
    private RadioMenuItem fs3;
    @FXML
    private CheckMenuItem bold;
    @FXML
    private CheckMenuItem italic;
    @FXML
    private RadioMenuItem ff1;
    @FXML
    private RadioMenuItem ff2;
    @FXML
    private RadioMenuItem ff3;
    @FXML
    private MenuItem about;
    private List<Task> tasks = new ArrayList<>();
    @FXML
    private MenuBar menuBar;

    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        statusCB.getItems().addAll("open", "closed");
        loadTasksFromFile();
        updateTotalCount();
        result.setText("");
       
    }    

    @FXML
    private void exitHandle(ActionEvent event) {
        ((Stage)menuBar.getScene().getWindow()).close();
    }

    public boolean validate(){
          if (nameTF.getText().isEmpty()) {
              showAlert("warning","Validation Error",null,"Please enter an name!");
              return false;
          }

          
          if (titleTF.getText().isEmpty()) {
              showAlert("warning","Validation Error",null,"Please enter a title!");
              return false;
          }

          if (statusCB.getValue() == null) {
                showAlert("warning","Validation Error",null,"Please select a status!");
                return false;
          }

          
            
            if (datePacker.getValue() == null) {
                showAlert("warning","Validation Error",null,"Please select a date!");
                return false;
            }

            return true;
       
    }
    
    public void showAlert(String type,String title, String header,String content){
            Alert alert=null;
            if(type.equals("information")){
               alert = new Alert(Alert.AlertType.INFORMATION); 
            }else if(type.equals("warning")){
               alert = new Alert(Alert.AlertType.WARNING);
            }
            alert.setTitle(title);
            alert.setHeaderText(header);
            alert.setContentText(content);
            alert.showAndWait();
    }
   


    private void clearForm() {
        nameTF.clear();
        titleTF.clear();
        datePacker.setValue(null);
        statusCB.setValue(null);

        }
    @FXML
    private void applyFontStyle() {

        if (ff1.isSelected()) {
            fontFamily = ff1.getText();
        } else if (ff2.isSelected()) {
            fontFamily = ff2.getText();
        } else if (ff3.isSelected()) {
            fontFamily = ff3.getText();
        }

    
        if (fs1.isSelected()) {
            fontSize = 10;
        } else if (fs2.isSelected()) {
            fontSize = 12;
        } else if (fs3.isSelected()) {
            fontSize = 13;
        }

        fontWeight = bold.isSelected() ? "bold" : "normal";
        fontStyle = italic.isSelected() ? "italic" : "normal";

         applyStyle();
     
   }
    private void applyStyle() {
    root.setStyle(
        "-fx-font-family: '" + fontFamily + "';" +
        "-fx-font-size: " + fontSize + "px;" +
        "-fx-font-weight: " + fontWeight + ";" +
        "-fx-font-style: " + fontStyle + ";" 
       
    );
}

    @FXML
    private void aboutHandle(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Application Info");
        alert.setHeaderText("Job Application System");

        alert.setContentText(
                "Application Name: Task Management  System\n" +
                "Purpose: Manage and organize Task applications \n" +
                "Developer: Reem Alshorafa"
        );

        alert.show();
    }
   private void loadTasksFromFile() {
    try {
      
        URL resource = getClass().getResource("/data/tasks.csv");
        
        if (resource == null) {
            System.out.println("File not found!");
            return;
        }

        Path path = Paths.get(resource.toURI());
        
        try (Stream<String> lines = Files.lines(path)) {
            tasks = lines.skip(1)
                    .map(line -> line.split(","))
                    .map(data -> new Task(
                            Integer.parseInt(data[0].trim()), 
                            data[1],
                            data[2],
                            data[3],
                            data[4]
                    ))
                    .collect(Collectors.toList());

            listView.getItems().setAll(tasks);
            total.setText("" + tasks.size());
        }
    } catch (Exception e) {
        e.printStackTrace(); // هذا سيطبع لكِ الخطأ بالتفصيل في الـ Output
        showAlert("warning", "File Error", null, "Failed to load tasks!");
    }
}
    @FXML
    private void saveHandle(ActionEvent event){

        if (!validate()) {
            return;
        }

        try {

            // 2. create task id
            int id = tasks.stream()
                    .mapToInt(Task::getId)
                    .max()
                    .orElse(0) + 1;

            Task task = new Task(
                id,
                titleTF.getText(),
                statusCB.getValue(),
                nameTF.getText(),
                datePacker.getValue().toString()
            );

            tasks.add(task);

            FileWriter fw = new FileWriter("src/data/tasks.csv", true);
            fw.write(
                task.getId() + "," +
                task.getTitle() + "," +
                task.getStatus() + "," +
                task.getAddedBy() + "," +
                task.getDate() + "\n"
            );
            fw.close();

            listView.getItems().add(task);
            updateTotalCount();

            clearForm();

            showAlert("information", "Success", null, "Task added successfully!");

        } catch (Exception e) {
            showAlert("warning", "Error", null, "Failed to save task!");
        }
   }
    private void updateTotalCount() {
        total.setText(String.valueOf(listView.getItems().size()));
    }

    @FXML
    private void reemTasksHandle(ActionEvent event) {
        String output = tasks.stream()
        .filter(t -> t.getAddedBy().equalsIgnoreCase("reem"))
        .sorted(Comparator.comparingInt(Task::getId))
        .map(Task::getTitle)
        .collect(Collectors.joining(","));
         result.setText(output.isEmpty() ? "No tasks found" : output);
    }

    @FXML
    private void first4Handle(ActionEvent event) {
        String output = tasks.stream()
        .sorted(Comparator.comparing(Task::getDate))
        .limit(4)
        .map(Task::getTitle)
        .collect(Collectors.joining(","));
        result.setText(output.isEmpty() ? "No tasks found" : output);
    }

    @FXML
   private void startAHandle(ActionEvent event) {

    String output = tasks.stream()
        .map(Task::getTitle)
        .filter(title -> title.toLowerCase().startsWith("a"))
        .filter(title -> title.length() == 7)
        .collect(Collectors.joining(", "));

    result.setText(output.isEmpty() ? "No tasks found" : output);
}

    @FXML
    private void highestHandle(ActionEvent event) {
        tasks.stream()
        .collect(Collectors.groupingBy(Task::getAddedBy, Collectors.counting()))
        .entrySet().stream()
        .max(Map.Entry.comparingByValue())
        .ifPresent(entry -> result.setText( entry.getKey() + " : " + entry.getValue()));
    }

    @FXML
    private void openCloseHandle(ActionEvent event) {


        long openCount = tasks.stream()
                .filter(t -> t.getStatus().equalsIgnoreCase("open"))
                .count();

        long closedCount = tasks.stream()
                .filter(t -> t.getStatus().equalsIgnoreCase("closed"))
                .count();

        result.setText("Open: " + openCount + " | Closed: " + closedCount);

    }

    @FXML
    private void reemTasksCountHandle(ActionEvent event) {
        long count = tasks.stream()
        .filter(t -> t.getAddedBy().equalsIgnoreCase("reem"))
        .count();
         result.setText( ""+count);
    }
    }

    
