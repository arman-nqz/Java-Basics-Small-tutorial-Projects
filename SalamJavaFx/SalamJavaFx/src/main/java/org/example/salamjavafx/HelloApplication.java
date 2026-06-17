package org.example.salamjavafx;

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

    private Label label01;
    private TextField textField01;

    @Override
    public void start(Stage primaryStage) throws IOException {

        //Labels
        label01 = new Label();
        label01.setText("Mard Kir gonde dare nzdik mishe.");

        //TextField
        textField01 = new TextField();
        textField01.setPromptText("Enter your Name here.");

        //buttons

        Button hiButton = new Button();
        hiButton.setText("Kiresho bgir!");
        hiButton.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                label01.setText("ajab kiri dari daii");
            }
        });


        Button nextButton = new Button();
        nextButton.setText("Next");
        nextButton.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                String name = textField01.getText().trim();
                label01.setText("jendeye khodami "+ name+" .");
            }
        });


        Button resetButton = new Button();
        resetButton.setText("Reset");
        resetButton.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                label01.setText("Mard Kir gonde dare nzdik mishe.");
            }
        });

        //Root
        FlowPane root = new FlowPane(10,10);
        root.setAlignment(Pos.CENTER);

        root.getChildren().add(hiButton);
        root.getChildren().add(label01);
        root.getChildren().add(nextButton);
        root.getChildren().add(textField01);
        root.getChildren().add(resetButton);

        //Scene
        Scene scene = new Scene(root,250,200);

        //Stage (Window)
        primaryStage.setTitle("Ahval Porsi");
        primaryStage.setScene(scene);
        primaryStage.show();



    }

    public static void main(String[] args) {
        launch();
    }
}