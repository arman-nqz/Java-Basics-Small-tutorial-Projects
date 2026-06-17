module org.example.rotatingshit {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.rotatingshit to javafx.fxml;
    exports org.example.rotatingshit;
}