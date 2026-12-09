package com.example.proyecto_pizzeria.parteCliente;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.javafx.FontIcon;

import java.io.IOException;

public class ControllerDrawerCliente {

    FontIcon icono = new FontIcon(FontAwesomeSolid.HOME);
    FontIcon icono2 = new FontIcon(FontAwesomeSolid.PIZZA_SLICE);
    FontIcon icono3 = new FontIcon(FontAwesomeSolid.LIST);
    FontIcon icono4 = new FontIcon(FontAwesomeSolid.USER);
    FontIcon icono5 = new FontIcon(FontAwesomeSolid.DOOR_OPEN);

    @FXML
    HBox drawer;


    @FXML
    VBox drawer2;

    @FXML
    StackPane panelCambiante;
    @FXML
    Button botonInicio, botonCarta,botonPedido,botonCerrar,botonPerfil;

    @FXML
    public void initialize(){

        icono.setIconSize(18);
        icono.setIconColor(Color.WHITE);

        icono2.setIconSize(18);
        icono2.setIconColor(Color.WHITE);

        icono3.setIconSize(18);
        icono3.setIconColor(Color.WHITE);

        icono4.setIconSize(18);
        icono4.setIconColor(Color.WHITE);

        icono5.setIconSize(18);
        icono5.setIconColor(Color.WHITE);

        botonInicio.setGraphic(icono);
        botonCarta.setGraphic(icono2);
        botonPedido.setGraphic(icono3);
        botonPerfil.setGraphic(icono4);
        botonCerrar.setGraphic(icono5);

           mostrarInicio();

    }

    @FXML
    public void mostrarDrawer() {

        boolean mostrar = !drawer2.isVisible();

        if(!mostrar){
            drawer.setStyle(" -fx-background-color: transparent;");
        }else{
            drawer.setStyle(" -fx-background-color: #a00000;");
        }

        drawer2.setVisible(mostrar);

    }

    private void cargarVista(String ruta) {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(ruta));
            Parent vista = loader.load();

            panelCambiante.getChildren().clear();

            panelCambiante.getChildren().add(vista);
        } catch (IOException e) {

        }
    }

    @FXML
    private void mostrarInicio() {

        cargarVista("inicioCliente.fxml");
    }

    @FXML
    private void mostrarPizzas() {

        cargarVista("cartaCliente.fxml");
    }

    @FXML
    private void mostrarPedidos() {

        cargarVista("misPedidos.fxml");

    }

    @FXML
    private void mostrarPerfil() {

        cargarVista("perfilCliente.fxml");
    }

}


