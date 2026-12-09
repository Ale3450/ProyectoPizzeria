package com.example.proyecto_pizzeria.partePropietario;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.javafx.FontIcon;

public class ControllerInicioProp {

    FontIcon icono = new FontIcon(FontAwesomeSolid.PIZZA_SLICE);
    FontIcon icono2 = new FontIcon(FontAwesomeSolid.USER);
    FontIcon icono3 = new FontIcon(FontAwesomeSolid.SHOPPING_CART);
    FontIcon icono4 = new FontIcon(FontAwesomeSolid.COINS);

    @FXML
    Button iconoP, iconoC,iconoPe,iconoD;

    @FXML
    public void initialize(){

        icono.setIconSize(25);
        icono.setIconColor(Color.DARKRED);

        icono2.setIconSize(25);
        icono2.setIconColor(Color.DARKRED);

        icono3.setIconSize(25);
        icono3.setIconColor(Color.DARKRED);

        icono4.setIconSize(25);
        icono4.setIconColor(Color.DARKRED);

        iconoP.setDisable(false);
        iconoC.setDisable(false);
        iconoPe.setDisable(false);
        iconoD.setDisable(false);

        iconoP.setGraphic(icono);
        iconoC.setGraphic(icono2);
        iconoPe.setGraphic(icono3);
        iconoD.setGraphic(icono4);
    }


}
