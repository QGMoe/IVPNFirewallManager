package top.qiguaideaaaa.ivpnfirewallmanager.connecthelper;

import io.github.palexdev.materialfx.controls.MFXToggleButton;
import javafx.fxml.FXML;
import javafx.stage.Stage;
import top.qiguaideaaaa.ivpnfirewallmanager.ui.ControllerManager;
import top.qiguaideaaaa.ivpnfirewallmanager.ui.UIController;

import static top.qiguaideaaaa.ivpnfirewallmanager.connecthelper.ConnectHelperI18n.*;
public class HelperController extends UIController {
    private Stage stage;
    public HelperController(){
        ControllerManager.register(getClass().getName(),this);
    }
    @FXML
    protected MFXToggleButton connectButton;
    @FXML
    protected void onToggleAction(){
        /*
        if(!connectButton.isSelected()){
            IVPNConnectionTask helper = new IVPNConnectionTask();
            connectButton.disableProperty().bind(helper.valueProperty());
            connectButton.textProperty().bind(helper.messageProperty());
            Thread thread = new Thread(helper);
            thread.start();
        }
        */
    }
    public void setStage(Stage newStage){
        stage = newStage;
    }

    @Override
    public void refreshI18n() {
        stage.setTitle(getTranslated(CONNECT_HELPER_TITLE));
    }
}
