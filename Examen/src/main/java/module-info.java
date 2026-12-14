module org.example.examen {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires com.oracle.database.jdbc;


    opens org.example.examen to javafx.fxml;
    opens org.example.examen.controller to javafx.fxml;
    exports org.example.examen;
    opens org.example.examen.model to javafx.base;


}