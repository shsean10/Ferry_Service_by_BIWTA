module com.example.ferry_service_by_biwta {
    requires javafx.controls;
    requires javafx.fxml;

    opens Sameer_2411709 to javafx.fxml, javafx.base;
    exports Sameer_2411709;

    opens Noor_2222161.controller to javafx.fxml;
    exports Noor_2222161.controller;
    opens Noor_2222161.model to javafx.fxml, javafx.base;
    exports Noor_2222161.model;

    opens Shaykh_2412506 to javafx.fxml;
    exports Shaykh_2412506;
    exports Shaykh_2412506.controller;
    opens Shaykh_2412506.controller to javafx.fxml;
    exports Shaykh_2412506.nonUser;
    opens Shaykh_2412506.nonUser to javafx.fxml, javafx.base;
    exports Shaykh_2412506.User;
    opens Shaykh_2412506.User to javafx.fxml, javafx.base;

    opens login to javafx.fxml, javafx.base, javafx.graphics;
    exports login;
    opens nonUser to javafx.fxml, javafx.base;
    exports nonUser;
    opens SEAN_2412489.HeadOfMaintenance to javafx.fxml, javafx.base;
    exports SEAN_2412489.HeadOfMaintenance;
    opens SEAN_2412489.VehicleDriver to javafx.fxml, javafx.base;
    exports SEAN_2412489.VehicleDriver;
}
