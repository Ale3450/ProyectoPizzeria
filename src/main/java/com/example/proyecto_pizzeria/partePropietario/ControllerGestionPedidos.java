package com.example.proyecto_pizzeria.partePropietario;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.javafx.FontIcon;

public class ControllerGestionPedidos {

    FontIcon icono = new FontIcon(FontAwesomeSolid.SHOPPING_CART);

    @FXML
    Button bIcono;

    @FXML
    public void initialize(){
        icono.setIconSize(20);
        icono.setIconColor(Color.DARKRED);

        bIcono.setGraphic(icono);
    }

}
