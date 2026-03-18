package co.edu.uvpalmira.fpoo.pfoe.s05.javafx.vargas.juan;

import java.io.IOException;
import javafx.fxml.FXML;

public class SecondaryController {

    @FXML
    private void switchToPrimary() throws IOException {
        App.setRoot("primary");
    }
}