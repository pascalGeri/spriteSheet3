module btaahaus.spritesheet3 {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.almasb.fxgl.all;
    opens btaahaus.spritesheet3 to javafx.fxml;
    exports btaahaus.spritesheet3;
}
