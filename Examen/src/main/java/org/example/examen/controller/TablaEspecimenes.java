package org.example.examen.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.scene.control.TableColumn;
import org.example.examen.model.Arbol;
import org.example.examen.model.Arbusto;
import org.example.examen.model.Especimen;
import org.example.examen.model.PlantaOrnamental;

public class TablaEspecimenes {

    public static void configurar(TableColumn<Especimen, String> colCodigo,
                                  TableColumn<Especimen, String> colEspecimen,
                                  TableColumn<Especimen, String> colNombre,
                                  TableColumn<Especimen, String> colAltura,
                                  TableColumn<Especimen, String> colEstacion,
                                  TableColumn<Especimen, String> colFecha,
                                  TableColumn<Especimen, String> colNativa,
                                  TableColumn<Especimen, String> colEspina,
                                  TableColumn<Especimen, String> colCerco,
                                  TableColumn<Especimen, String> colColor,
                                  TableColumn<Especimen, String> colRaiz,
                                  TableColumn<Especimen, String> colFruto,
                                  TableColumn<Especimen, String> colAmbiente,
                                  TableColumn<Especimen, String> colFlor) {
        colCodigo.setCellValueFactory(c -> texto(c.getValue().getCodigo()));
        colEspecimen.setCellValueFactory(c -> texto(c.getValue().getTipo()));
        colNombre.setCellValueFactory(c -> texto(c.getValue().getNombreCientifico()));
        colAltura.setCellValueFactory(c -> texto(c.getValue().getAlturaCm() + " cm (" + c.getValue().getTamano() + ") "));
        colEstacion.setCellValueFactory(c -> texto(c.getValue().getEstacion()));
        colFecha.setCellValueFactory(c -> texto(c.getValue().getFecha().toString()));
        colNativa.setCellValueFactory(c -> texto(siNo(c.getValue().isNativo())));

        colEspina.setCellValueFactory(c -> {
            if (c.getValue() instanceof Arbusto a) {
                return texto(a.isTieneEspinas() ? "Sí (usar guantes)" : "No");
            }
            return texto("-");
        });
        colCerco.setCellValueFactory(c ->{
            if (c.getValue() instanceof Arbusto a) {
                return texto(siNo(a.isCercoVivo()));
            }
            return texto("-");
        });

        colColor.setCellValueFactory(c -> {
            if (c.getValue() instanceof Arbol a) {
                return texto(a.getColorHoja());
            }
            return texto("-");
        });

        colRaiz.setCellValueFactory(c -> {
            if (c.getValue() instanceof Arbol a) {
                return texto(a.getTipoRaiz());
            }
            return texto("-");
        });

        colFruto.setCellValueFactory(c -> {
            if (c.getValue() instanceof Arbol a) {
                return texto(siNo(a.isDaFruto()));
            }
            return texto("-");
        });

        colAmbiente.setCellValueFactory(c -> {
            if (c.getValue() instanceof PlantaOrnamental p) {
                return texto(p.isAptaInterior() ? "Interior" : "Exterior");
            }
            return texto("-");
        });

        colFlor.setCellValueFactory(c -> {
            if (c.getValue() instanceof PlantaOrnamental p) {
                return texto(siNo(p.isDaFlor()));
            }
            return texto("-");
        });
    }

    private static SimpleStringProperty texto(String valor) {
        return new SimpleStringProperty(valor);
    }

    private static String siNo(boolean valor) {
        return valor ? "Sí" : "No";
    }
}
