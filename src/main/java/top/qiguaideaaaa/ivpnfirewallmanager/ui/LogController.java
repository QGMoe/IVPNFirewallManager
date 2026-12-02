package top.qiguaideaaaa.ivpnfirewallmanager.ui;

import io.github.palexdev.materialfx.controls.MFXButton;
import io.github.palexdev.materialfx.controls.MFXCheckbox;
import io.github.palexdev.materialfx.controls.MFXComboBox;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import top.qiguaideaaaa.ivpnfirewallmanager.MainApplication;
import top.qiguaideaaaa.ivpnfirewallmanager.SystemLogManager;
import top.qiguaideaaaa.log.config.QiguaiLoggerConfig;
import top.qiguaideaaaa.ivpnfirewallmanager.i18n.UII18n;
import top.qiguaideaaaa.log.LogLevel;
import top.qiguaideaaaa.log.logger.Logger;
import top.qiguaideaaaa.log.prefix.LogPrefix;

import java.io.IOException;
import java.util.Objects;

import static top.qiguaideaaaa.ivpnfirewallmanager.i18n.UII18n.*;

public class LogController extends UIController{
    public static final String SUBSYSTEM_NAME = "LogUI";
    public static final String CONTROLLER_NAME = "LogController";
    private static final Logger logger = SystemLogManager.getLogger(SUBSYSTEM_NAME);
    private static Stage stage = null;
    private static LogController controller;
    public LogController(){
        ControllerManager.register(CONTROLLER_NAME,this);
    }
    @FXML
    protected VBox logPanel;
    @FXML
    protected MFXButton settingLogClear;
    @FXML
    protected MFXComboBox<LogLevelString> levelBox;
    @FXML
    protected MFXCheckbox settingLevelPrefix;
    @FXML
    protected void settingLogClearAction(){
        SystemLogManager.clear();
    }
    private void onSettingLogDisplayLevelAction(LogLevel newLogLevel){
        Logger logger = SystemLogManager.getLogger();
        LogLevel oldLevel = logger.getRecordLogLevel();
        if(oldLevel == newLogLevel) return;
        logger.setRecordLogLevel(newLogLevel);
    }
    @FXML
    protected void onSettingShowLevelPrefixAction(){
        Logger logger = SystemLogManager.getLogger();
        if(settingLevelPrefix.isSelected()) logger.displayPrefixForAllPanel(LogPrefix.PrefixType.LEVEL);
        else logger.hidePrefixForAllPanel(LogPrefix.PrefixType.LEVEL);
    }
    public static void initialise() throws IOException {
        if(stage != null && controller != null){
            logger.warn("Log Controller had initialised");
            return;
        }
        if(controller != null){
            logger.error("Log Controller initialisation had failed,please restart this application");
            return;
        }
        logger.debug("Log Controller initialising");
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource(UIResource.LOG_FXML));
        fxmlLoader.setResources(UII18n.getResourceBundle());
        stage = new Stage();
        Scene scene = new Scene(fxmlLoader.load());
        controller = fxmlLoader.getController();
        controller.initComboBox();
        stage.setTitle(getTranslated(LOG_TITLE));
        stage.setScene(scene);

    }
    public static void createAndShow() throws IOException {
        if(stage != null){
            if (!stage.isShowing()) {
                stage.show();
            }
            stage.requestFocus();
            return;
        }
        if(controller != null){
            logger.error("can't show log window");
        }
        logger.warn("Log Controller hadn't initialised, trying initialising");
        initialise();
    }
    public VBox getLogPanel(){
        return this.logPanel;
    }
    /*
     * Private Area
     */
    private void initComboBox(){
        levelBox.setItems(LogLevelString.levels);
        LogLevelString defaultLevel = LogLevelString.getByLevel(QiguaiLoggerConfig.getLogLevel());
        levelBox.setText(defaultLevel.toString());
        levelBox.setValue(defaultLevel);
        levelBox.selectIndex(LogLevelString.levels.indexOf(defaultLevel));
        levelBox.setOnHidden(event -> {
            LogLevelString level = levelBox.getValue();
            if(level==null) level= LogLevelString.getByString(levelBox.getText());
            if(level !=null){
                this.onSettingLogDisplayLevelAction(level.level);
            }
        });
    }
    private static class LogLevelString{
        public static ObservableList<LogLevelString> levels;
        public final LogLevel level;
        private String showString;
        static {
            levels = FXCollections.observableArrayList();
            for(int i=LogLevel.values().length-1;i>=0;i--){
                levels.add(new LogLevelString(LogLevel.values()[i]));
            }
        }
        private LogLevelString(LogLevel level){
            this.level = level;
            showString = getTranslated(getTranslateKey(level));
        }
        public static String getTranslateKey(LogLevel level){
            String key;
            switch (level){
                case INFO -> key = LOG_MENU_LEVEL_INFORMATION;
                case WARN -> key = LOG_MENU_LEVEL_WARN;
                case DEBUG -> key = LOG_MENU_LEVEL_DEBUG;
                case ERROR, FATAL -> key = LOG_MENU_LEVEL_ERROR;
                case TRACE -> key = LOG_MENU_LEVEL_TRACE;
                default -> throw new IllegalArgumentException();
            }
            return key;
        }
        public static LogLevelString getByLevel(LogLevel level){
            for(LogLevelString levelString:levels){
                if(levelString.level == level){
                    return levelString;
                }
            }
            return null;
        }
        public static LogLevelString getByString(String str){
            for(LogLevelString level:LogLevelString.levels){
                if(Objects.equals(level.toString(), str)){
                    return level;
                }
            }
            return null;
        }
        public void updateText(){
            this.showString = getTranslated(getTranslateKey(level));
        }
        @Override
        public String toString(){
            return this.showString;
        }
    }
    /*
     * I18n Only
     */
    public void refreshI18n(){
        stage.setTitle(getTranslated(LOG_TITLE));
        settingLogClear.setText(getTranslated(LOG_MENU_SETTING_clearLog));

        LogLevelString levelString = levelBox.getValue();
        if(levelString==null) levelString = LogLevelString.getByString(levelBox.getText());
        for(LogLevelString level:LogLevelString.levels){
            level.updateText();
        }
        levelBox.setItems(LogLevelString.levels.sorted());
        levelBox.setItems(LogLevelString.levels);
        if(levelString!=null){
            levelBox.setValue((levelString!=LogLevelString.levels.get(0))?LogLevelString.levels.get(0):LogLevelString.levels.get(1));
            levelBox.setValue(levelString);
        }
        levelBox.setFloatingText(getTranslated(LOG_MENU_LEVEL));
        levelBox.requestLayout();

        settingLevelPrefix.setText(getTranslated(LOG_MENU_PREFIX_LEVEL));
    }
}
