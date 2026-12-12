module org.example.examen {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.examen to javafx.fxml;
    exports org.example.examen;
}