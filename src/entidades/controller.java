package entidades;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class controller {

    @FXML private TextField txtId;
    @FXML private TextArea txtRespuesta;

    private cliente cliente = new cliente();

    @FXML
    public void buscar() {

        try {

            int clave = Integer.parseInt(txtId.getText());

            String res = cliente.buscar(
                    "172.29.23.170",
                    5000,
                    clave
            );

            txtRespuesta.setText(res);

        } catch (Exception e) {
            txtRespuesta.setText("ID inválido");
        }
    }
}