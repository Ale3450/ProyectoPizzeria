package com.example.proyecto_pizzeria.partePropietario;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.javafx.FontIcon;

import java.io.IOException;

public class ControllerDrawer {

    @FXML
    HBox drawer;


    @FXML
    VBox drawer2;

    @FXML
    StackPane panelCambiante;

    FontIcon icono = new FontIcon(FontAwesomeSolid.HOME);
    FontIcon icono2 = new FontIcon(FontAwesomeSolid.PIZZA_SLICE);
    FontIcon icono3 = new FontIcon(FontAwesomeSolid.USER);
    FontIcon icono4 = new FontIcon(FontAwesomeSolid.SHOPPING_CART);
    FontIcon icono5 = new FontIcon(FontAwesomeSolid.LIST);
    FontIcon icono6 = new FontIcon(FontAwesomeSolid.DOOR_OPEN);
    FontIcon icono7 = new FontIcon(FontAwesomeSolid.USER);

    @FXML
    Button botonInicio,botonPizza,botonCliente,botonTop,botonPedido,botonCerrar,botonPerfil;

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

        icono6.setIconSize(18);
        icono6.setIconColor(Color.WHITE);

        icono7.setIconSize(18);
        icono7.setIconColor(Color.WHITE);

        botonInicio.setGraphic(icono);
        botonPizza.setGraphic(icono2);
        botonCliente.setGraphic(icono3);
        botonTop.setGraphic(icono4);
        botonPedido.setGraphic(icono5);
        botonCerrar.setGraphic(icono6);
        botonPerfil.setGraphic(icono7);

        mostrarInicio();
    }

    @FXML
    public void mostrarDrawer() {

        boolean mostrar = !drawer2.isVisible();

        //drawer.setVisible(mostrar);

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

        cargarVista("inicioPropietario.fxml");
    }

    @FXML
    private void mostrarPizzas() {

        cargarVista("gestionPizza.fxml");
    }

    @FXML
    private void mostrarClientes() {

        cargarVista("gestionCliente.fxml");

    }

    @FXML
    private void mostrarTop() {

        cargarVista("topClientes.fxml");
    }

    @FXML
    private void mostrarPedidos() {

        cargarVista("gestionPedidos.fxml");
    }

    @FXML
    private void mostrarArea() {
        cargarVista("perfilPropietario.fxml");
    }

    //Propiedad: onMouseClicked en el StackPane principal
   /* public void cerrarDrawer(MouseEvent mouseEvent) {

        if (drawer.isVisible()) {

            drawer.setVisible(false);
            drawer2.setVisible(false);
        }
    }*/
}
