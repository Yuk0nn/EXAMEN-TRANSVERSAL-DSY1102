module cl.duoc.demo {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;
    requires java.sql;

    opens cl.duoc.demo to javafx.fxml;
    exports cl.duoc.demo;
}