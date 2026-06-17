module org.example.scenebuildertest {
    requires javafx.fxml;
    requires com.jfoenix;
    requires javafx.controls;


    opens org.example.scenebuildertest to javafx.fxml;
    exports org.example.scenebuildertest;
}