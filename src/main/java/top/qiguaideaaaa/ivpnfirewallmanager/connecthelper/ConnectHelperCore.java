package top.qiguaideaaaa.ivpnfirewallmanager.connecthelper;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.MenuItem;
import javafx.stage.Stage;
import top.qiguaideaaaa.ivpnfirewallmanager.MainApplication;
import top.qiguaideaaaa.ivpnfirewallmanager.api.WindowsApi;
import top.qiguaideaaaa.ivpnfirewallmanager.i18n.I18nManager;
import top.qiguaideaaaa.ivpnfirewallmanager.module.IFMModule;
import top.qiguaideaaaa.ivpnfirewallmanager.ui.ControllerManager;
import top.qiguaideaaaa.ivpnfirewallmanager.ui.UIResource;
import top.qiguaideaaaa.log.logger.Logger;

import java.io.IOException;
import static top.qiguaideaaaa.ivpnfirewallmanager.connecthelper.ConnectHelperI18n.*;
public final class ConnectHelperCore implements IFMModule {
    private static final Logger logger = ConnectHelperLogManager.getLogger();
    private static Stage stage = null;
    private IVPNStatus connectionStatus = IVPNStatus.DISCONNECTED;
    //private IVPNConnectionTask connectionTask = null;
    private HelperController controller;
    private ConnectHelperThread thread;
    @Override
    public void initialise() {
        FXMLLoader loader = new FXMLLoader(MainApplication.class.getResource(UIResource.CONNECT_HELPER_FXML));
        loader.setResources(ConnectHelperI18n.getResourceBundle());
        stage = new Stage();
        try {
            Scene scene = new Scene(loader.load());
            stage.setScene(scene);
            stage.setTitle(getTranslated(CONNECT_HELPER_TITLE));
        } catch (IOException e) {
            logger.error("Couldn't initialise ConnectHelper",e);
        }
        MenuItem item= WindowsApi.addEntryMenuToSetting(getTranslated(MAIN_MENU_SETTING_ITEM));
        item.setOnAction(event -> {
            if(stage.isShowing()){
                stage.requestFocus();
            }else{
                stage.show();
            }
        });
        controller = ControllerManager.getController(HelperController.class.getName());
        controller.setStage(stage);
        thread = new ConnectHelperThread(this,controller);
        thread.setDaemon(true);
        thread.start();
        I18nManager.addOnLanguageSwitchListener(language-> item.setText(getTranslated(MAIN_MENU_SETTING_ITEM)));
        logger.info("Connect Helper loaded");
    }

    @Override
    public void stop() throws InterruptedException {
        thread.exit();
        thread.join();
    }

    @Override
    public String getIdenticalName() {
        return ConnectHelperLogManager.SYSTEM_NAME;
    }

    public boolean setConnectionStatus(IVPNStatus newConnectionStatus){
        if(connectionStatus == newConnectionStatus) return false;
        connectionStatus = newConnectionStatus;
        return true;
    }
    /*
    public IVPNConnectionTask connect(){
        if(!this.setConnectionStatus(IVPNStatus.CONNECTING)){
            return null;
        }
        connectionTask = new IVPNConnectionTask();
        return connectionTask;
    }
    */
    /*
    public IVPNConnectionTask getConnectionTask(){
        return this.connectionTask;
    }
    */
}
