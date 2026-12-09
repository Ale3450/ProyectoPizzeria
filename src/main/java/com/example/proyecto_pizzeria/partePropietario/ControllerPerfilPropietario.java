package com.example.proyecto_pizzeria.partePropietario;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.javafx.FontIcon;

public class ControllerPerfilPropietario {

    FontIcon icono = new FontIcon(FontAwesomeSolid.USER);
    FontIcon icono4 = new FontIcon(FontAwesomeSolid.USER);
    FontIcon icono2 = new FontIcon(FontAwesomeSolid.ENVELOPE);
    FontIcon icono3 = new FontIcon(FontAwesomeSolid.LOCK);

    @FXML
    Button iconoN, iconoU,iconoC,iconoCC;

    @FXML
    public void initialize(){

        iconoN.setGraphic(iniciarBotones(25,Color.DARKRED, icono4));
        iconoU.setGraphic(iniciarBotones(25,Color.DARKRED, icono));
        iconoC.setGraphic(iniciarBotones(25,Color.DARKRED, icono3));
        iconoCC.setGraphic(iniciarBotones(25,Color.DARKRED, icono2));

    }



    public FontIcon iniciarBotones(int size, Color color, FontIcon ic){
        ic.setIconSize(25);
        ic.setIconColor(Color.DARKRED);

        return ic;
    }


}
