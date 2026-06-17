package org.example.javafxrecap;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    private Label myLabel;
    private Button myButton;
    private TextField myText;

    @Override
    public void start(Stage primaryStage) throws IOException {
        primaryStage.setTitle("Recap for JavaFx");

        myButton = new Button();
        myLabel = new Label();
        myText = new TextField();

        myLabel.setText("This is my Sha la la");

        myText.setPromptText("Enter your name");

        myButton.setText("Touch Me!");
        myButton.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                String name = myText.getText().trim();
                myLabel.setText(name +" you touched my Ding DonG DonG!");
            }
        });

        //
        FlowPane root = new FlowPane(10,10);
        root.setAlignment(Pos.CENTER);
        root.getChildren().add(myLabel);
        root.getChildren().add(myText);
        root.getChildren().add(myButton);

        Scene scene = new Scene(root, 250,200);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}