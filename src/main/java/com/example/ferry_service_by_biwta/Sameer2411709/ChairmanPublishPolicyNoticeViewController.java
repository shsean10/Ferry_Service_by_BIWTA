package com.example.ferry_service_by_biwta.Sameer2411709;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class ChairmanPublishPolicyNoticeViewController {

    @FXML private TextField noticeIdTextField;
    @FXML private ComboBox<String> categoryComboBox;
    @FXML private TextField titleTextField;
    @FXML private DatePicker publishDatePicker;
    @FXML private TextArea descriptionTextArea;

    @FXML private TableView<PolicyNotice> noticeTableView;
    @FXML private TableColumn<PolicyNotice, String> noticeIdCol;
    @FXML private TableColumn<PolicyNotice, String> titleCol;
    @FXML private TableColumn<PolicyNotice, String> categoryCol;
    @FXML private TableColumn<PolicyNotice, LocalDate> dateCol;
    @FXML private TableColumn<PolicyNotice, String> descCol;

    private ArrayList<PolicyNotice> noticeList;

    public void initialize() {
        noticeList = new ArrayList<PolicyNotice>();
        categoryComboBox.getItems().addAll("Safety Directive", "Weather Advisory", "Fare Circular", "Terminal Rule");

        noticeIdCol.setCellValueFactory(new PropertyValueFactory<PolicyNotice, String>("noticeId"));
        titleCol.setCellValueFactory(new PropertyValueFactory<PolicyNotice, String>("title"));
        categoryCol.setCellValueFactory(new PropertyValueFactory<PolicyNotice, String>("category"));
        dateCol.setCellValueFactory(new PropertyValueFactory<PolicyNotice, LocalDate>("publishDate"));
        descCol.setCellValueFactory(new PropertyValueFactory<PolicyNotice, String>("description"));
    }

    @FXML
    public void publishNoticeButtonOnAction(ActionEvent event) {
    }

    @FXML
    public void backToDashboardButtonOnAction(ActionEvent event) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("BIWTAChairmanDashboard.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
