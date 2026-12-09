package com.example.proyecto_pizzeria.parteCliente;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.javafx.FontIcon;

public class ControllerCarta {

    FontIcon icono = new FontIcon(FontAwesomeSolid.PIZZA_SLICE);

    @FXML
    Button botonCarta;

    @FXML
    public void initialize(){

        icono.setIconSize(18);
        icono.setIconColor(Color.DARKRED);

        botonCarta.setGraphic(icono);
    }
}
