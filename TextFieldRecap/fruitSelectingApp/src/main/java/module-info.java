module org.example.fruitselectingapp {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.fruitselectingapp to javafx.fxml;
    exports org.example.fruitselectingapp;
}