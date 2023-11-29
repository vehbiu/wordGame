module me.vehbi.wordgame {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens me.vehbi.wordgame to javafx.fxml;
    exports me.vehbi.wordgame;
}