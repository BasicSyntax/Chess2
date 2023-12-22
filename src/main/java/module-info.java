module com.idreesrobinson.chessfour {
    requires javafx.controls;
    requires javafx.fxml;

    exports com.idreesrobinson.chessfour.view;
    opens com.idreesrobinson.chessfour.view to javafx.fxml;

    exports com.idreesrobinson.chessfour.controller;
    opens com.idreesrobinson.chessfour.controller to javafx.fxml;
    exports com.idreesrobinson.chessfour.model;
    opens com.idreesrobinson.chessfour.model to javafx.fxml;
    exports com.idreesrobinson.chessfour.model.gamemodels;
    opens com.idreesrobinson.chessfour.model.gamemodels to javafx.fxml;
}