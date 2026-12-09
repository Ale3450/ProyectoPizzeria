module com.example.proyecto_pizzeria {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.ikonli.fontawesome5;


    opens com.example.proyecto_pizzeria to javafx.fxml;
    exports com.example.proyecto_pizzeria;
    exports com.example.proyecto_pizzeria.partePropietario;
    opens com.example.proyecto_pizzeria.partePropietario to javafx.fxml;
    exports com.example.proyecto_pizzeria.parteCliente;
    opens com.example.proyecto_pizzeria.parteCliente to javafx.fxml;
}