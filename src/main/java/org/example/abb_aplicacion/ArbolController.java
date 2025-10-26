package org.example.abb_aplicacion;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;

public class ArbolController {

    @FXML private Canvas canvas;
    @FXML private TextField txtDato;
    @FXML private TextArea txtResultado;

    private ArbolBinarioBusqueda<Integer> arbol = new ArbolBinarioBusqueda<>();

    @FXML
    public void agregarDato() {
        try {
            int valor = Integer.parseInt(txtDato.getText());
            arbol.agregar(valor);
            txtResultado.setText("Dato agregado: " + valor);
            dibujarArbol();
        } catch (NumberFormatException e) {
            txtResultado.setText("Debe ingresar un número válido.");
        }
    }

    @FXML
    public void eliminarDato() {
        try {
            int valor = Integer.parseInt(txtDato.getText());
            arbol.eliminar(valor);
            txtResultado.setText("Dato eliminado: " + valor);
            dibujarArbol();
        } catch (NumberFormatException e) {
            txtResultado.setText("Debe ingresar un número válido.");
        }
    }

    @FXML
    public void borrarArbol() {
        arbol.borrarArbol();
        txtResultado.setText("Árbol borrado.");
        dibujarArbol();
    }


    @FXML
    public void recorridoInOrden() {
        txtResultado.setText("InOrden: " + arbol.obtenerRecorrido("inorden"));
    }

    @FXML
    public void recorridoPreOrden() {
        txtResultado.setText("PreOrden: " + arbol.obtenerRecorrido("preorden"));
    }

    @FXML
    public void recorridoPostOrden() {
        txtResultado.setText("PostOrden: " + arbol.obtenerRecorrido("postorden"));
    }

    @FXML
    public void recorridoAmplitud() {
        txtResultado.setText("Amplitud: " + arbol.obtenerRecorrido("amplitud"));
    }


    @FXML
    public void mostrarAltura() {
        txtResultado.setText("Altura del árbol: " + arbol.obtenerAltura());
    }

    @FXML
    public void mostrarPeso() {
        txtResultado.setText("Peso (número de nodos): " + arbol.obtenerPeso());
    }

    @FXML
    public void mostrarHojas() {
        txtResultado.setText("Cantidad de hojas: " + arbol.contarHojas());
    }

    @FXML
    public void mostrarMayor() {
        Integer mayor = arbol.obtenerMayor();
        txtResultado.setText(mayor == null ? "Árbol vacío." : "Nodo mayor: " + mayor);
    }

    @FXML
    public void mostrarMenor() {
        Integer menor = arbol.obtenerMenor();
        txtResultado.setText(menor == null ? "Árbol vacío." : "Nodo menor: " + menor);
    }

    // --- Dibujar árbol ---
    private void dibujarArbol() {
        GraphicsContext g = canvas.getGraphicsContext2D();
        g.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        dibujarNodo(g, arbol.getRaiz(), canvas.getWidth() / 2, 40, canvas.getWidth() / 4);
    }

    private void dibujarNodo(GraphicsContext g, Nodo<Integer> nodo, double x, double y, double offset) {
        if (nodo == null) return;

        g.setFill(Color.LIGHTGREEN);
        g.fillOval(x - 15, y - 15, 30, 30);
        g.setStroke(Color.BLACK);
        g.strokeOval(x - 15, y - 15, 30, 30);
        g.strokeText(String.valueOf(nodo.getValor()), x - 5, y + 5);

        if (nodo.getIzquierda() != null) {
            g.strokeLine(x, y, x - offset, y + 50);
            dibujarNodo(g, nodo.getIzquierda(), x - offset, y + 50, offset / 2);
        }
        if (nodo.getDerecha() != null) {
            g.strokeLine(x, y, x + offset, y + 50);
            dibujarNodo(g, nodo.getDerecha(), x + offset, y + 50, offset / 2);
        }
    }
}


