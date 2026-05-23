package kalkulatorjava;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class KalkulatorController {

    @FXML
    private TextField angka1Field;

    @FXML
    private TextField angka2Field;

    @FXML
    private Label hasilLabel;

    private double getAngka1() {
        return Double.parseDouble(angka1Field.getText());
    }

    private double getAngka2() {
        return Double.parseDouble(angka2Field.getText());
    }

    @FXML
    private void tambah() {
        hasilLabel.setText(String.valueOf(getAngka1() + getAngka2()));
    }

    @FXML
    private void kurang() {
        hasilLabel.setText(String.valueOf(getAngka1() - getAngka2()));
    }

    @FXML
    private void kali() {
        hasilLabel.setText(String.valueOf(getAngka1() * getAngka2()));
    }

    @FXML
    private void bagi() {
        hasilLabel.setText(String.valueOf(getAngka1() / getAngka2()));
    }
}