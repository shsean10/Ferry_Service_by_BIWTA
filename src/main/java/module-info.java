module com.example.ferry_service_by_biwta {
    requires javafx.controls;
    requires javafx.fxml;


    opens Shaykh_2412506 to javafx.fxml;
    exports Shaykh_2412506;
    exports Shaykh_2412506.FerryCaptainController;
    opens Shaykh_2412506.FerryCaptainController to javafx.fxml;
    exports Shaykh_2412506.controller;
    opens Shaykh_2412506.controller to javafx.fxml;
}