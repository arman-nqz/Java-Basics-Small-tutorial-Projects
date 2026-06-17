module org.example.salamjavafx {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.salamjavafx to javafx.fxml;
    exports org.example.salamjavafx;
}