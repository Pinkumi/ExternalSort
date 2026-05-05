module com.remonado.externalsort {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.remonado.externalsort to javafx.fxml;
    exports com.remonado.externalsort;
}