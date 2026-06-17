package org.example.textfieldrecap;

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
        label01.setText("Please type your text.");

        //TextField
        textField01 = new TextField();
        textField01.setPromptText("Type here.");

        //button
        Button button01 = new Button();
        button01.setText("Submit");
        button01.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                String text = textField01.getText();
                label01.setText(text);
            }
        });

        //flowPane (root)
        FlowPane root = new FlowPane(10,10);
        root.setAlignment(Pos.CENTER);

        root.getChildren().add(label01);
        root.getChildren().add(textField01);
        root.getChildren().add(button01);

        //Scene
        Scene scene = new Scene(root,400,450);

        //Stage
        primaryStage.setScene(scene);
        primaryStage.setTitle("save text");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}