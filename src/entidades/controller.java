package entidades;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class controller {

    @FXML
    private TextField txtUsuario;

    @FXML
    private TextArea txtRespuesta;

    private cliente cliente = new cliente();

    @FXML
    public void ingreso() {
        operar("INGRESO");
    }

    @FXML
    public void salidaAlmuerzo() {
        operar("SALIDA_ALMUERZO");
    }

    @FXML
    public void entradaAlmuerzo() {
        operar("ENTRADA_ALMUERZO");
    }

    @FXML
    public void salida() {
        operar("SALIDA");
    }

    private void operar(String accion) {

        try {

            String usuario = txtUsuario.getText();

            String res = cliente.enviar(
                    "192.168.100.30",
                    5000,
                    usuario,
                    accion
            );

            txtRespuesta.setText(res);

        } catch (Exception e) {
            txtRespuesta.setText("Error");
        }
    }
}