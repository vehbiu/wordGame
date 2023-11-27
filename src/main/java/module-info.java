module me.vehbi.wordgame {
    requires javafx.controls;
    requires javafx.fxml;


    opens me.vehbi.wordgame to javafx.fxml;
    exports me.vehbi.wordgame;
}