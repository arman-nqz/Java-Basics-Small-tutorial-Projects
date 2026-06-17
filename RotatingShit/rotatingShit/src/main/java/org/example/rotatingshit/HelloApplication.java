package org.example.rotatingshit;

import javafx.application.Application;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.BoxBlur;
import javafx.scene.effect.Reflection;
import javafx.scene.layout.FlowPane;
import javafx.scene.transform.Rotate;
import javafx.scene.transform.Scale;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application implements EventHandler {

    public Label label;
    private Button rotate;
    private Button blur;
    private Button scale;
    private Button resetAll;

    private double angel;
    private Rotate rotater;

    private double blurVal;
    private BoxBlur boxBlur;

    private double scaleFactor;
    private Scale scaler;

    private Reflection reflection;
    @Override
    public void start(Stage stage) throws IOException {
        //Animations
        rotater = new Rotate();
        angel = 0.0;

        blurVal = 1.0;
        boxBlur = new BoxBlur(1,1,1);

        scaleFactor = 1;
        scaler = new Scale(scaleFactor,scaleFactor);

        reflection = new Reflection();
        //Labels
        label = new Label("");
        label.setText("This is my label.");
        //buttons
        rotate = new Button("rotate");
        blur = new Button("Blur");
        scale = new Button("scale");
        resetAll = new Button("Reset All");

        //actions
        rotate.setOnAction(this);
        blur.setOnAction(this);
        scale.setOnAction(this);
        resetAll.setOnAction(this);

        //flowPlane(root)
        FlowPane root = new FlowPane(Orientation.HORIZONTAL, 20,20);
        root.setAlignment(Pos.CENTER);

        root.getChildren().addAll(rotate,blur,scale,label);
        root.getChildren().add(resetAll);

        //Scene
        Scene scene = new Scene(root,400, 120);

        //Stage
        stage.setTitle("Animations in JavaFx");
        stage.setScene(scene);
        stage.show();

        //Setup Transformation
        rotate.getTransforms().add(rotater);
        scale.getTransforms().add(scaler);

        //Reflection
        reflection.setTopOpacity(0.7);
        reflection.setBottomOpacity(0.3);
        //adding reflection to the label
        label.setEffect(reflection);

    }

    public static void main(String[] args) {
        launch();
    }

    @Override
    public void handle(Event event) {
        if(event.getSource().equals(rotate)){
            angel += 15.0;
            rotater.setAngle(angel);
            rotater.setPivotX(rotate.getWidth()/2);
            rotater.setPivotY(rotate.getHeight()/2);
        }
        if(event.getSource().equals(blur)){
            //each time button is pressed blur changes
            if(blurVal != 5){
                blurVal++;
                blur.setEffect(boxBlur);
                blur.setText("Blur On!");
            }else {
                blurVal = 0;
                blur.setEffect(null);
                blur.setText("Blur Off.");
            }
            boxBlur.setWidth(blurVal);
            boxBlur.setHeight(blurVal);
        }
        if(event.getSource().equals(scale)){
            scaleFactor += 0.1;
            if(scaleFactor > 2) scaleFactor = 1;

            scaler.setX(scaleFactor);
            scaler.setY(scaleFactor);
        }
        if(event.getSource().equals(resetAll)){
            //reset rotate button
            angel = 0.0;
            rotater.setAngle(0.0);
            rotater.setPivotX(rotate.getWidth()/2);
            rotater.setPivotY(rotate.getHeight()/2);

            //reset blur
            blur.setEffect(null);
            blurVal = 0.0;
            blur.setText("Blur");

            //reset scale
            scaleFactor = 1;
            scaler.setX(scaleFactor);
            scaler.setY(scaleFactor);
        }

    }
}