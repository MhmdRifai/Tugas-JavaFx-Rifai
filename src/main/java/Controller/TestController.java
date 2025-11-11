package Controller;

import Model.Sensor;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

/**
 * FXML Controller class
 *
 * @author mrifa
 */
public class TestController implements Initializable {

    @FXML
    private TextField txtIdSensor;
    @FXML
    private TextField txtNamaSensor;
    @FXML
    private TextField txtNilai;
    @FXML
    private TextField txtSatuan;
    @FXML
    private TableView<Sensor> tvSensor;
    @FXML
    private TableColumn<Sensor, String> colIdSensor;
    @FXML
    private TableColumn<Sensor, String> colNamaSensor;
    @FXML
    private TableColumn<Sensor, String> colNilai;
    @FXML
    private TableColumn<Sensor, String> colSatuan;

    private ObservableList<Sensor> dataSensor;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        dataSensor = FXCollections.observableArrayList();

        dataSensor.add(new Sensor("S001", "Sensor Suhu", "28.5", "°C"));
        dataSensor.add(new Sensor("S002", "Sensor Kelembapan", "60", "%"));

        colIdSensor.setCellValueFactory(new PropertyValueFactory<>("idSensor"));
        colNamaSensor.setCellValueFactory(new PropertyValueFactory<>("namaSensor"));
        colNilai.setCellValueFactory(new PropertyValueFactory<>("nilai"));
        colSatuan.setCellValueFactory(new PropertyValueFactory<>("satuan"));

        tvSensor.setItems(dataSensor);

        tvSensor.getSelectionModel().selectedItemProperty().addListener(
            (observable, oldValue, newValue) -> showSensorDetails(newValue));
    }

    private void showSensorDetails(Sensor sensor) {
        if (sensor != null) {
            txtIdSensor.setText(sensor.getIdSensor());
            txtNamaSensor.setText(sensor.getNamaSensor());
            txtNilai.setText(sensor.getNilai());
            txtSatuan.setText(sensor.getSatuan());
        } else {
            clearFields();
        }
    }

    @FXML
    private void handleAddSensor(ActionEvent event) {
        String id = txtIdSensor.getText();
        String nama = txtNamaSensor.getText();
        String nilai = txtNilai.getText();
        String satuan = txtSatuan.getText();

        if (id.isEmpty() || nama.isEmpty() || nilai.isEmpty() || satuan.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Input Error", "Semua field harus diisi!");
            return;
        }

        Sensor baru = new Sensor(id, nama, nilai, satuan);
        dataSensor.add(baru);
        clearFields();
        showAlert(Alert.AlertType.INFORMATION, "Sukses", "Data Sensor berhasil ditambahkan.");
    }

    @FXML
    private void handleEditSensor(ActionEvent event) {
        Sensor selectedSensor = tvSensor.getSelectionModel().getSelectedItem();

        if (selectedSensor != null) {
            selectedSensor.setIdSensor(txtIdSensor.getText());
            selectedSensor.setNamaSensor(txtNamaSensor.getText());
            selectedSensor.setNilai(txtNilai.getText());
            selectedSensor.setSatuan(txtSatuan.getText());

            tvSensor.refresh();
            showAlert(Alert.AlertType.INFORMATION, "Sukses", "Data Sensor berhasil diubah.");
        } else {
            showAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih sensor yang ingin diubah.");
        }
    }

    @FXML
    private void handleDeleteSensor(ActionEvent event) {
        Sensor selectedSensor = tvSensor.getSelectionModel().getSelectedItem();

        if (selectedSensor != null) {
            dataSensor.remove(selectedSensor);
            clearFields();
            showAlert(Alert.AlertType.INFORMATION, "Sukses", "Data Sensor berhasil dihapus.");
        } else {
            showAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih sensor yang ingin dihapus.");
        }
    }

    private void clearFields() {
        txtIdSensor.clear();
        txtNamaSensor.clear();
        txtNilai.clear();
        txtSatuan.clear();
        tvSensor.getSelectionModel().clearSelection();
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
