package com.example.proyecto_pizzeria.parteCliente;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.javafx.FontIcon;

public class ControllerDrawerCliente {

    FontIcon icono = new FontIcon(FontAwesomeSolid.HOME);
    FontIcon icono2 = new FontIcon(FontAwesomeSolid.PIZZA_SLICE);
    FontIcon icono3 = new FontIcon(FontAwesomeSolid.LIST);
    FontIcon icono4 = new FontIcon(FontAwesomeSolid.USER);
    FontIcon icono5 = new FontIcon(FontAwesomeSolid.DOOR_OPEN);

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

    }
}


