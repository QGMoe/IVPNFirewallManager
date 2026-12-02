package top.qiguaideaaaa.ivpnfirewallmanager.ui;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import top.qiguaideaaaa.ivpnfirewallmanager.MainApplication;
import top.qiguaideaaaa.ivpnfirewallmanager.i18n.UII18n;

import java.io.IOException;
import static top.qiguaideaaaa.ivpnfirewallmanager.i18n.UII18n.*;
public class AboutController extends UIController {
    public static final String CONTROLLER_NAME = "AboutController";
    private static Stage stage = null;
    public AboutController(){
        ControllerManager.register(CONTROLLER_NAME,this);
    }
    protected static void createAndShow() throws IOException {
        if(stage != null){
            if (!stage.isShowing()) {
                stage.show();
            }
            stage.requestFocus();
            return;
        }
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource(UIResource.ABOUT_FXML));
        fxmlLoader.setResources(UII18n.getResourceBundle());
        stage = new Stage();
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle(getTranslated(ABOUT_TITLE));
        stage.setScene(scene);
        stage.show();
    }
    /*
     * I18n Only
     */
    @FXML
    protected Text textVersion;
    @FXML
    protected Text textCreditors;
    @Override
    public void refreshI18n() {
        stage.setTitle(getTranslated(ABOUT_TITLE));
        textVersion.setText(getTranslated(ABOUT_TEXT_VERSION));
        textCreditors.setText(getTranslated(ABOUT_TEXT_CREDITORS));
    }
}
