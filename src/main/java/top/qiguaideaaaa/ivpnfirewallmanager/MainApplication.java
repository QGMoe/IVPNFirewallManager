package top.qiguaideaaaa.ivpnfirewallmanager;

import com.sun.jna.platform.win32.Kernel32;
import com.sun.jna.platform.win32.WinNT;
import io.github.palexdev.materialfx.theming.UserAgentBuilder;
import io.github.palexdev.materialfx.theming.JavaFXThemes;
import io.github.palexdev.materialfx.theming.MaterialFXStylesheets;
import fr.brouillard.oss.cssfx.CSSFX;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import top.qiguaideaaaa.base.win32.library.Shell32;
import top.qiguaideaaaa.ivpnfirewallmanager.util.alert.Alerter;
import top.qiguaideaaaa.ivpnfirewallmanager.firewall.FirewallCloseTask;
import top.qiguaideaaaa.ivpnfirewallmanager.i18n.I18nManager;
import top.qiguaideaaaa.ivpnfirewallmanager.i18n.UII18n;
import top.qiguaideaaaa.ivpnfirewallmanager.module.ModuleInitializer;
import top.qiguaideaaaa.ivpnfirewallmanager.ui.*;
import top.qiguaideaaaa.ivpnfirewallmanager.firewall.FirewallCore;
import top.qiguaideaaaa.ivpnfirewallmanager.firewall.FirewallThread;
import top.qiguaideaaaa.log.logger.Logger;
import top.qiguaideaaaa.log.LogLevel;
import top.qiguaideaaaa.log.cell.TextLogCell;
import top.qiguaideaaaa.log.factory.ILoggerFactory;
import top.qiguaideaaaa.log.factory.LoggerFactory;
import top.qiguaideaaaa.log.list.ArrayLogList;
import top.qiguaideaaaa.log.panel.javafx.VBoxLogPanel;
import top.qiguaideaaaa.log.utils.Reporter;
import top.qiguaideaaaa.base.win32.tool.Win32Tools;

import java.io.IOException;

public class MainApplication extends Application {
    public static final String MUTEX_NAME = "IVPNFirewallManager";
    private static volatile FirewallCore firewallCore;
    private static WinNT.HANDLE mutex = null;
    private static final Logger logger = SystemLogManager.getLogger();
    public static void exitProgram(){
        ModuleInitializer.stopAll();
        FirewallCloseTask task = FirewallThread.stopFirewallManager();
        Thread thread = new Thread(task);
        thread.start();
        try {
            thread.join();
        } catch (InterruptedException e) {
            logger.error("Error occurred while closing Firewall Manager",e);
        }
        if(mutex != null) Kernel32.INSTANCE.ReleaseMutex(mutex);
        System.exit(0);
    }
    public static FirewallCore getFirewallCore(){
        return firewallCore;
    }
    @Override
    public void start(Stage stage) throws IOException {
        initFX();
        mutex = Win32Tools.getMutex(MUTEX_NAME);
        if(mutex == null){
            Alerter.alertAlreadyRunning();
            return;
        }
        initLogger();
        initStage(stage);
        MainController controller = ControllerManager.getController(MainController.CONTROLLER_NAME);
        Alerter.initialise(stage,controller.getPane());
        initI18n();
        ModuleInitializer.initialise();
        if(!checkPermission()){
            Alerter.alertNoAdminPermission();
            logger.warn("Permission is not enough, some functions may work improperly");
        }else{
            logger.debug("Got Administrator Permission");
        }
        firewallCore = new FirewallCore();
        logger.info("Program initialised");
    }
    /*
     * 私人方法区域
     */
    private static void initLogger(){
        if(logger == null){
            Reporter.error("Log System hadn't initialized");
            return;
        }
        try {
            LogController.initialise();
        } catch (IOException e) {
            logger.error("Can't initialise log controller",e);
            return;
        }
        LogController controller = ControllerManager.getController(LogController.CONTROLLER_NAME);
        ILoggerFactory factory = LoggerFactory.getILoggerFactory();
        factory.addLogPanel(new VBoxLogPanel<>(new ArrayLogList(),
                controller.getLogPanel(),
                TextLogCell.class,
                TextLogCell::new));
        logger.info("Log System has initialised successfully");
    }
    private static void initI18n(){
        MainController controller = ControllerManager.getController(MainController.CONTROLLER_NAME);
        I18nManager.setLanguageChooseMenu(controller.getLanguageMenuList());
        I18nManager.initialise();
    }
    /**
     * 初始化MaterialFX的主题UI
     */
    private static void initFX(){
        CSSFX.start();

        UserAgentBuilder.builder()
                .themes(JavaFXThemes.MODENA) // Optional if you don't need JavaFX's default theme, still recommended though
                .themes(MaterialFXStylesheets.forAssemble(true)) // Adds the MaterialFX's default theme. The boolean argument is to include legacy controls
                .setDeploy(true)
                .setResolveAssets(true)
                .build()
                .setGlobal();
    }
    private static void initStage(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource(UIResource.MAIN_FXML));
        fxmlLoader.setResources(UII18n.getResourceBundle());
        Parent parent = fxmlLoader.load();
        Scene scene = new Scene(parent);
        stage.setTitle(UII18n.getTranslated(UII18n.MAIN_TITLE));
        stage.setScene(scene);
        stage.setOnCloseRequest(event -> {
            if (FirewallThread.isRunning()) {
                event.consume();
                if (!Alerter.alertProgramExit()) {
                    return;
                }
            }
            exitProgram();
        });
        stage.show();
        MainController.setStage(stage);
    }
    private boolean checkPermission(){
        return Shell32.INSTANCE.IsUserAnAdmin() !=0;
    }
    /*
     * 程序入口
     */
    public static void main(String[] args) {
        Reporter.setRecordLogLevel(LogLevel.TRACE);
        launch();
    }
}