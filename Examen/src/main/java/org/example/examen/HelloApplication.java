package org.example.examen;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {

    //Ventana principal: todas las pantallas se muestran dentro de ella
    private static Stage ventana;


    @Override
    public void start(Stage stage) throws IOException {
        ventana = stage;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("inicio-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1280, 720);
        stage.setTitle("Vivero Las Brujas");
        stage.setScene(scene);
        stage.show();
    }

    public static FXMLLoader cambiarVista(String archivoFxml) {
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource(archivoFxml));
            ventana.setScene(new Scene(loader.load()));
            ventana.centerOnScreen();
            return loader;
        } catch (IOException e) {
            throw new RuntimeException("No se pudo abrir la pantalla" + archivoFxml + ": " + e.getMessage(), e);
        }
    }
}
