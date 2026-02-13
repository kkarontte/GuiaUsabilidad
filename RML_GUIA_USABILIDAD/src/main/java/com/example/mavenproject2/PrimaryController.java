package com.example.mavenproject2;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

public class PrimaryController {

    @FXML
    private ListView<String> temasList;

    @FXML
    private Label contenidoLabel;

    @FXML
    public void initialize() {
        temasList.getItems().addAll(
                "Qué es la usabilidad",
                "Características de una interfaz",
                "Atributos de la usabilidad",
                "Beneficios de la usabilidad",
                "Medición de la usabilidad",
                "Pruebas de usabilidad",
                "Diseño de la interfaz",
                "Diseño visual",
                "Elementos interactivos"
        );

        temasList.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, newVal) -> mostrarContenido(newVal)
        );
    }

    private void mostrarContenido(String tema) {
        if (tema == null) return;

        switch (tema) {
            case "Qué es la usabilidad":
                contenidoLabel.setText(
                        "La usabilidad es la disciplina que estudia cómo diseñar aplicaciones\n" +
                        "y sitios web para que los usuarios puedan interactuar con ellos de\n" +
                        "forma fácil, cómoda e intuitiva."
                );
                break;

            case "Características de una interfaz":
                contenidoLabel.setText(
                        "• Útil: permite realizar las tareas para las que fue diseñada.\n\n" +
                        "• Fácil de usar: eficiente, rápida y práctica.\n\n" +
                        "• Fácil de aprender: se aprende en poco tiempo.\n\n" +
                        "• Elegante: un buen diseño mejora la percepción del usuario."
                );
                break;

            case "Atributos de la usabilidad":
                contenidoLabel.setText(
                        "• Facilidad de aprendizaje.\n\n" +
                        "• Eficiencia una vez aprendida.\n\n" +
                        "• Facilidad de recuerdo con el paso del tiempo.\n\n" +
                        "• Baja tasa de errores.\n\n" +
                        "• Satisfacción del usuario."
                );
                break;

            case "Beneficios de la usabilidad":
                contenidoLabel.setText(
                        "• Reducción de costes de aprendizaje y soporte.\n\n" +
                        "• Optimización del tiempo y los recursos.\n\n" +
                        "• Disminución de errores.\n\n" +
                        "• Aumento de la satisfacción del usuario."
                );
                break;

            case "Medición de la usabilidad":
                contenidoLabel.setText(
                        "• Efectividad: si el usuario alcanza su objetivo.\n\n" +
                        "• Eficiencia: esfuerzo necesario para conseguirlo.\n\n" +
                        "• Satisfacción: grado de agrado del usuario."
                );
                break;

            case "Pruebas de usabilidad":
                contenidoLabel.setText(
                        "• Evaluación heurística: revisión según reglas de diseño.\n\n" +
                        "• Caminata cognitiva: expertos simulan el comportamiento del usuario."
                );
                break;

            case "Diseño de la interfaz":
                contenidoLabel.setText(
                        "Principios básicos:\n\n" +
                        "• Familiaridad.\n" +
                        "• Consistencia.\n" +
                        "• Legibilidad.\n" +
                        "• Mínima sorpresa.\n" +
                        "• Recuperabilidad ante errores.\n\n" +
                        "Cuadros de diálogo:\n\n" +
                        "• Adaptados al nivel del usuario.\n" +
                        "• Mensajes claros y positivos.\n" +
                        "• Sensibles a la cultura del usuario."
                );
                break;

            case "Diseño visual":
                contenidoLabel.setText(
                        "• Colores: usar pocos colores y mantener coherencia.\n\n" +
                        "• Fuentes: tamaño legible y proporcional a la pantalla.\n\n" +
                        "• Iconos: equilibrio entre atractivo visual y claridad.\n\n" +
                        "• Distribución: uso de retículas y estilos para organizar elementos."
                );
                break;

            case "Elementos interactivos":
                contenidoLabel.setText(
                        "• Informar al usuario cuando el sistema tarda en responder.\n\n" +
                        "• Mostrar mensajes de progreso para evitar incertidumbre."
                );
                break;

            default:
                contenidoLabel.setText("Selecciona un tema de usabilidad...");
        }
    }
}
