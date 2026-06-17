package org.example.helloworld;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.net.StandardSocketOptions;


public class HelloApplication extends Application {
    private Label myLabel;
    private TextField myTextField;

    @Override
    public void start(Stage primaryStage) throws Exception {
         primaryStage.setTitle("Hello JavaFx world!");

         myLabel = new Label();
         myLabel.setText("Chaghal keii to?");

         myTextField = new TextField();
         myTextField.setPromptText("Malek in chaqal kist?");

         Button button = new Button();
         button.setText("Save");

         button.setOnAction(new EventHandler<ActionEvent>() {
             @Override
             public void handle(ActionEvent event) {
                 String name = myTextField.getText().trim();
                 myLabel.setText("Saheb in Ob chaqal "+name+" mibashad.");
             }
         });

//        StackPane root = new StackPane();
        FlowPane flowRoot = new FlowPane(10,10);
        flowRoot.setAlignment(Pos.CENTER);

        flowRoot.getChildren().add(button);
        flowRoot.getChildren().add(myLabel);
        flowRoot.getChildren().add(myTextField);
        Scene scene = new Scene(flowRoot,250,200);
        primaryStage.setScene(scene);
        primaryStage.show();


    }

    public static void main(String[] args) {
        launch();
    }
}