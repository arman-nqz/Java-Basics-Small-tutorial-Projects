package org.example.fruitselectingapp;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;
import java.io.IOException;

public class HelloApplication extends Application implements EventHandler {

    public Label title;
    public Label response;
    public Label selected;
    public String fruits;

    public CheckBox BananaCB;
    public CheckBox MangoCB;
    public CheckBox GrapeCB;
    public CheckBox AppleCB;

    @Override
    public void start(Stage stage) throws IOException {

        //Labels
        title = new Label();
        title.setText("Choose your favorite Fruit(s): ");
        response = new Label();
        response.setText("");
        selected = new Label();
        selected.setText("");


        //CheckBoxes
        BananaCB = new CheckBox("Banana");
        MangoCB = new CheckBox("Mango");
        GrapeCB = new CheckBox("Grape");
        AppleCB = new CheckBox("Apple");

        //Register our checkboxes
        BananaCB.setOnAction(this);
        MangoCB.setOnAction(this);
        GrapeCB.setOnAction(this);
        AppleCB.setOnAction(this);

        //buttons
        Button clear = new Button("Clear");
        clear.setText("clear all");
        clear.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                response.setText("");
                selected.setText("");
                BananaCB.setSelected(false);
                MangoCB.setSelected(false);
                GrapeCB.setSelected(false);
                AppleCB.setSelected(false);
            }
        });

        Button submit = new Button();
        submit.setText("submit");
        submit.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                showAll();
            }
        });

        //FlowPane(root)
        FlowPane root = new FlowPane(Orientation.VERTICAL,20,20);
        root.setAlignment(Pos.CENTER);

        root.getChildren().add(title);
        root.getChildren().addAll(BananaCB,MangoCB,GrapeCB,AppleCB,response,selected);
        root.getChildren().add(submit);
        root.getChildren().add(clear);

        //Scene
        Scene scene = new Scene(root,400,450);

        //Stage
        stage.setScene(scene);
        stage.setTitle("Fruit Store App");
        stage.show();



    }
    void showAll(){
        fruits = "";
        if(BananaCB.isSelected()) fruits += " Banana ";
        if(MangoCB.isSelected()) fruits += " Mango ";
        if(GrapeCB.isSelected()) fruits += " Grape ";
        if(AppleCB.isSelected()) fruits += " Apple ";
        selected.setText("Selected Fruits: "+fruits);
    }

    public static void main(String[] args) {
        launch();
    }

    @Override
    public void handle(Event event) {
        Object fruitChecked = event.getSource();

        if(BananaCB.equals(fruitChecked)){
            if (BananaCB.isSelected()){
                response.setText("Banana selected.");
            }else response.setText("Banana cleared!");

        }

        if(MangoCB.equals(fruitChecked)){
            if(MangoCB.isSelected()){
                response.setText("Mango is selected.");
            }else response.setText("Mango is Cleared!");
        }

        if(GrapeCB.equals(fruitChecked)){
            if(GrapeCB.isSelected()){
                response.setText("Grape selected.");
            }else response.setText("Grape is cleared");
        }

        if(AppleCB.equals(fruitChecked)){
            if(AppleCB.isSelected()){
                response.setText("Apple is selected.");
            }else response.setText("Apple is cleared.");
        }
    }
}