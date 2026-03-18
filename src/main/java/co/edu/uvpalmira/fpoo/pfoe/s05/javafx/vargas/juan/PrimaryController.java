package co.edu.uvpalmira.fpoo.pfoe.s05.javafx.vargas.juan;

import java.io.IOException;
import javafx.fxml.FXML;

public class PrimaryController {

    @FXML
    private void switchToSecondary() throws IOException {
        App.setRoot("secondary");
    }
}
