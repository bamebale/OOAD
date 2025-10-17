module bank.bamebankmsystem {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires net.synedra.validatorfx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;

    opens bank.bamebankmsystem to javafx.fxml;
    opens bank.bamebankmsystem.controller to javafx.fxml;
    opens bank.bamebankmsystem.model to javafx.fxml, javafx.base, javafx.controls;
    exports bank.bamebankmsystem;
}