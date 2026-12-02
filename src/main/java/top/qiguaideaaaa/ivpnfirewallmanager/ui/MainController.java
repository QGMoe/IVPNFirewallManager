package top.qiguaideaaaa.ivpnfirewallmanager.ui;

import io.github.palexdev.materialfx.controls.MFXButton;
import io.github.palexdev.materialfx.controls.MFXToggleButton;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import top.qiguaideaaaa.ivpnfirewallmanager.SystemLogManager;
import top.qiguaideaaaa.ivpnfirewallmanager.firewall.FirewallCloseTask;
import top.qiguaideaaaa.ivpnfirewallmanager.firewall.ui.FirewallController;
import top.qiguaideaaaa.ivpnfirewallmanager.i18n.UII18n;
import top.qiguaideaaaa.log.LogLevel;
import top.qiguaideaaaa.log.logger.Logger;
import top.qiguaideaaaa.ivpnfirewallmanager.MainApplication;
import top.qiguaideaaaa.ivpnfirewallmanager.util.alert.Alerter;
import top.qiguaideaaaa.ivpnfirewallmanager.firewall.FirewallThread;

import java.io.File;
import java.io.IOException;

import static top.qiguaideaaaa.ivpnfirewallmanager.i18n.UII18n.MAIN_TITLE;
import static top.qiguaideaaaa.ivpnfirewallmanager.i18n.UII18n.getTranslated;

public class MainController extends UIController{
    private static Stage stage;
    public static final String SUB_SYSTEM_NAME = "UI";
    public static final String CONTROLLER_NAME = "MainController";
    private static final Logger logger = SystemLogManager.getLogger(SUB_SYSTEM_NAME);
    public MainController(){
        ControllerManager.register(CONTROLLER_NAME,this);
    }
    @FXML
    protected VBox vbox;
    @FXML
    protected MFXToggleButton managerButton;
    @FXML
    protected Label managerLabel;
    @FXML
    protected MFXButton fileChooseButton;
    @FXML
    protected MenuItem settingFirewall;
    @FXML
    protected Menu languageMenuList;
    @FXML
    protected Menu menuSetting;
    @FXML
    protected void onSettingFirewallAction() {
        if(!FirewallThread.isRunning()) return;
        try {
            FirewallController.createAndShow();
        } catch (IOException e) {
            e.printStackTrace();
            logger.error("Show Firewall Window Error",e);
        }
    }
    @FXML
    protected void onIVPNManagerButtonPressed(){
        if(managerButton.isSelected()){//这里的Selected是按钮还未更新前的状态
            managerButton.setDisable(true);
            logger.info("IVPN Manager stopping");
            this.managerLabel.setText(UII18n.getTranslated(UII18n.MAIN_Label_FIREWALL_STOPPING));
            FirewallCloseTask closeTask = FirewallThread.stopFirewallManager();
            closeTask.messageProperty().addListener((observable, oldValue, newValue) -> logger.log(newValue,LogLevel.INFO));
            closeTask.valueProperty().addListener((observable, oldValue, newValue) -> {
                boolean succeeded = false;
                switch (newValue){
                    case STOPPING:
                        return;
                    case WELL:
                        succeeded = true;
                        break;
                    case ALREADY_STOPPED:
                        succeeded = true;
                        logger.warn("IVPN Manager has stopped");
                        break;
                    case INTERRUPTED:
                        logger.error("Stopping Interrupted");
                        break;
                    case UNKNOWN:
                        logger.error("Stopping Failed: Unknown Error");
                    default:
                        logger.error("Unexpected Error:%s",newValue.name());
                        break;
                }
                managerButton.setDisable(false);
                if(succeeded){
                    managerButton.setSelected(false);
                    managerLabel.setText(UII18n.getTranslated(UII18n.MAIN_Label_FIREWALL));
                    settingFirewall.setDisable(true);
                }else{
                    settingFirewall.setDisable(false);
                    managerButton.setSelected(true);
                    managerButton.setText(UII18n.getTranslated(UII18n.MAIN_Label_FIREWALL_ERROR));
                }
            });
            closeTask.exceptionProperty().addListener((observable, oldValue, newValue) -> logger.error(newValue));
            Thread closeThread = new Thread(closeTask);
            closeThread.start();
        }else{
            FirewallThread.ErrorCode code = null;
            boolean succeeded = false;
            logger.info("IVPN Manager launching");
            code = FirewallThread.runFirewallManager(MainApplication.getFirewallCore(),managerButton,managerLabel);
            switch (code){
                case WELL:
                    succeeded = true;
                    managerLabel.setText(UII18n.getTranslated(UII18n.MAIN_Label_FIREWALL_LAUNCHING));
                    break;
                case ALREADY_RUNNING:
                    succeeded = true;
                    logger.info("IVPN Manager is running");
                    managerLabel.setText(UII18n.getTranslated(UII18n.MAIN_Label_FIREWALL_RUNNING));
                    break;
                case NO_IP_FILE:
                    Alerter.alertNoChosenFile();
                    logger.error("Because no file was chosen, IVPN Firewall Manager won't start.");
                    break;
                default:
                    logger.error("Unexpected Error:%s",code.name());
                    break;
            }
            if(succeeded) {
                settingFirewall.setDisable(false);
                managerButton.setDisable(true);
            }else{
                settingFirewall.setDisable(true);
                Platform.runLater(() -> managerButton.setSelected(false));

                this.managerLabel.setText(UII18n.getTranslated(UII18n.MAIN_Label_FIREWALL));
            }
        }
    }
    @FXML
    protected void onExitMenuClick(){
        if(FirewallThread.isRunning()){
            if(!Alerter.alertProgramExit()) return;
        }
        managerButton.setSelected(false);
        MainApplication.exitProgram();
    }
    @FXML
    protected void onAboutMenuClick(){
        try {
            AboutController.createAndShow();
        } catch (IOException e) {
            logger.error("Show About Window Error", e);
        }
    }
    @FXML
    protected void onLogMenuClick(){
        try {
            LogController.createAndShow();
        } catch (IOException e) {
            logger.error("Show Log Window Error", e);
        }
    }
    @FXML
    protected void onFileChooseButtonPressed(){
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Choose File");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Text File","*.txt"),
                new FileChooser.ExtensionFilter("All Files", "*.*")
        );
        File file = fileChooser.showOpenDialog(new Stage());
        if(file == null){
            logger.info("You haven't chosen a file!");
            return;
        }
        logger.info("You have chosen %s",file.getAbsolutePath());
        try{
            MainApplication.getFirewallCore().setIPFile(file);
        }catch (IllegalStateException e){
            logger.error("Couldn't set file:",e);
            return;
        }
        fileChosen = true;
        this.fileChooseButton.setText(file.getName());
    }
    public Menu getMenuSetting(){
        return this.menuSetting;
    }
    public Pane getPane(){
        return this.vbox;
    }
    public Menu getLanguageMenuList(){
        return this.languageMenuList;
    }
    public static void setStage(Stage stage1){
        stage = stage1;
    }
    /*
     * I18n Only
     */
    @FXML
    protected Label ipFileLabel;
    @FXML
    protected Menu menuApp;
    @FXML
    protected MenuItem menuAppExit;
    @FXML
    protected Menu menuHelp;
    @FXML
    protected MenuItem menuHelpLog;
    @FXML
    protected MenuItem menuHelpAbout;
    private boolean fileChosen = false;
    public void refreshI18n(){
        stage.setTitle(getTranslated(MAIN_TITLE));
        if(!fileChosen) fileChooseButton.setText(getTranslated(UII18n.MAIN_BUTTON_ipFileChooser));
        ipFileLabel.setText(getTranslated(UII18n.MAIN_LABEL_ipFileLabel));
        menuApp.setText(getTranslated(UII18n.MAIN_MENU_APP));
        menuAppExit.setText(getTranslated(UII18n.MAIN_MENU_APP_EXIT));
        menuSetting.setText(getTranslated(UII18n.MAIN_MENU_SETTING));
        languageMenuList.setText(getTranslated(UII18n.MAIN_MENU_SETTING_LANG));
        settingFirewall.setText(getTranslated(UII18n.MAIN_MENU_SETTING_FIREWALL));
        menuHelp.setText(getTranslated(UII18n.MAIN_MENU_HELP));
        menuHelpLog.setText(getTranslated(UII18n.MAIN_MENU_HELP_LOG));
        menuHelpAbout.setText(getTranslated(UII18n.MAIN_MENU_HELP_ABOUT));
    }
}