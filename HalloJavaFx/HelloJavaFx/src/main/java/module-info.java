module org.example.hellojavafx {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.hellojavafx to javafx.fxml;
    exports org.example.hellojavafx;
}