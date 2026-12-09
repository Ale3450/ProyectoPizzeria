package com.example.proyecto_pizzeria;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.javafx.FontIcon;

public class ControllerRegistro {

    FontIcon icono = new FontIcon(FontAwesomeSolid.USER);
    FontIcon iconoSe = new FontIcon(FontAwesomeSolid.USER);
    FontIcon iconoTer = new FontIcon(FontAwesomeSolid.ENVELOPE);
    FontIcon iconoCuar = new FontIcon(FontAwesomeSolid.LOCK);
    FontIcon iconoQui = new FontIcon(FontAwesomeSolid.LOCK);

    @FXML
    Button icono1, icono2, icono3, icono4, icono5;

    @FXML
    public void initialize(){

        icono.setIconSize(18);
        icono.setIconColor(Color.WHITE);

        iconoSe.setIconSize(18);
        iconoSe.setIconColor(Color.WHITE);

        iconoTer.setIconSize(18);
        iconoTer.setIconColor(Color.WHITE);

        iconoQui.setIconSize(18);
        iconoQui.setIconColor(Color.WHITE);

        iconoCuar.setIconSize(18);
        iconoCuar.setIconColor(Color.WHITE);

        icono1.setDisable(false);
        icono2.setDisable(false);
        icono3.setDisable(false);
        icono4.setDisable(false);
        icono5.setDisable(false);

        icono1.setGraphic(icono);
        icono2.setGraphic(iconoSe);
        icono3.setGraphic(iconoTer);
        icono4.setGraphic(iconoCuar);
        icono5.setGraphic(iconoQui);
    }
}
