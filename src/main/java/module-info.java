module com.example.ferry_service_by_biwta {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.ferry_service_by_biwta.Sameer2411709 to javafx.fxml, javafx.base;
    exports com.example.ferry_service_by_biwta.Sameer2411709;
    opens com.example.ferry_service_by_biwta.controller to javafx.fxml;
    exports com.example.ferry_service_by_biwta.controller;
    opens com.example.ferry_service_by_biwta.model to javafx.fxml, javafx.base;
    exports com.example.ferry_service_by_biwta.model;

    opens Shaykh_2412506 to javafx.fxml;
    exports Shaykh_2412506;
    exports Shaykh_2412506.controller;
    opens Shaykh_2412506.controller to javafx.fxml;
    exports Shaykh_2412506.nonUser;
    opens Shaykh_2412506.nonUser to javafx.fxml, javafx.base;
    exports Shaykh_2412506.User;
    opens Shaykh_2412506.User to javafx.fxml, javafx.base;

    opens SEAN_2412489 to javafx.fxml, javafx.base, javafx.graphics;
    exports SEAN_2412489;
    opens SEAN_2412489.nonUser to javafx.fxml, javafx.base;
    exports SEAN_2412489.nonUser;
    opens SEAN_2412489.HeadOfMaintenance to javafx.fxml, javafx.base;
    exports SEAN_2412489.HeadOfMaintenance;
    opens SEAN_2412489.VehicleDriver to javafx.fxml, javafx.base;
    exports SEAN_2412489.VehicleDriver;
}
