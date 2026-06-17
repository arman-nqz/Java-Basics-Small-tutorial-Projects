package org.example.lifecyclejavafx;

import javafx.application.Application;
import javafx.geometry.Orientation;
import javafx.scene.Scene;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        System.out.println("stare starts here.");
        //Buttons and Labels

        //FlowPane(root)
        FlowPane root = new FlowPane(Orientation.VERTICAL,5,5);

        //Scene
        Scene scene = new Scene(root,400,150);

        //Stage
        stage.setTitle("JavaFx Life Cycle");
        stage.setScene(scene);
        stage.show();

    }

    @Override
    public void init() throws Exception {
        super.init();
        System.out.println("Init starts here.");
    }

    @Override
    public void stop() throws Exception {
        super.stop();
        System.out.println("stop start here.");
    }

    public static void main(String[] args) {
        launch();
    }
}