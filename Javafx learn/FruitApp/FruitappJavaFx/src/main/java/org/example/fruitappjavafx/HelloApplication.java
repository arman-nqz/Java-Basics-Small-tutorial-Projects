package org.example.fruitappjavafx;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;


public class HelloApplication extends Application implements EventHandler<> {

    private Label title;
    private Label response;
    private Label selected;

    private CheckBox bananaCb;
    private CheckBox MangoCb;
    private CheckBox papayaCb;
    private CheckBox grapeFruitCb;

    private String fruits;

    @Override
    public void start(Stage primaryStage) throws Exception {
        primaryStage.setTitle("Favorite Fruit");

        title = new Label("What fruits do you like?");
        response = new Label("Nothing has been selected yet!");
        selected = new Label("");

        bananaCb = new CheckBox("banana");
        MangoCb = new CheckBox("Mango");
        papayaCb = new CheckBox("Papaya");
        grapeFruitCb = new CheckBox("Grapefruit");


        //Stage and Scene
        FlowPane root = new FlowPane(Orientation.VERTICAL, 5,5);
        root.setAlignment(Pos.CENTER);
        //controls
        root.getChildren().add(title);
        root.getChildren().addAll(bananaCb, MangoCb, papayaCb, grapeFruitCb, response, selected);

        //attach event listeners to check boxes

        Scene scene = new Scene(root,400,250);
        primaryStage.setScene(scene);
        primaryStage.show();
        showAll();

    }

    public void showAll() {
        fruits = "";
    }

    public static void main(String[] args) {
        launch();
    }


    public void handle(ActionEvent event) {
        Object fruitChecked = event.getSource();
        if (bananaCb.equals(fruitChecked)) {
            if (bananaCb.isSelected()) {
                response.setText("Banana selected");
            }else {
                response.setText("Banana Cleared!");
            }
        }

        if (MangoCb.equals(fruitChecked)) {
            if (MangoCb.isSelected()) {
                response.setText("Mango selected");
            }else {
                response.setText("Mango Cleared!");
            }
        }

        if (papayaCb.equals(fruitChecked)) {
            if (papayaCb.isSelected()) {
                response.setText("papaya selected");
            }else {
                response.setText("papaya Cleared!");
            }
        }

        if (grapeFruitCb.equals(fruitChecked)) {
            if (grapeFruitCb.isSelected()) {
                response.setText("papaya selected");
            }else {
                response.setText("papaya Cleared!");
            }
        }
    }

    @Override
    public void handle(Event event) {

    }
}