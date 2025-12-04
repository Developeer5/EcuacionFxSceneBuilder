module org.example.ecuacionfxscenebuilder {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens org.example.ecuacionfxscenebuilder to javafx.fxml;
    exports org.example.ecuacionfxscenebuilder;
}