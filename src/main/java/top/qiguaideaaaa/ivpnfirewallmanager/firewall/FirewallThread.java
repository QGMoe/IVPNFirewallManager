package top.qiguaideaaaa.ivpnfirewallmanager.firewall;

import io.github.palexdev.materialfx.controls.MFXToggleButton;
import javafx.application.Platform;
import javafx.scene.control.Label;
import top.qiguaideaaaa.ivpnfirewallmanager.util.alert.Alerter;
import top.qiguaideaaaa.ivpnfirewallmanager.i18n.DialogI18n;
import top.qiguaideaaaa.ivpnfirewallmanager.i18n.UII18n;
import top.qiguaideaaaa.log.logger.Logger;

import java.io.UncheckedIOException;
import java.nio.charset.MalformedInputException;

public class FirewallThread extends Thread{
    public static final String SUBSYSTEM_NAME = "Thread";
    private static final Logger logger = FirewallLogManager.getLogger(SUBSYSTEM_NAME);
    private static volatile boolean isRunning = false;
    private static volatile FirewallThread thread = null;
    private final FirewallCore core;
    private final MFXToggleButton managerButton;
    private final Label managerLabel;
    public FirewallThread(FirewallCore core, MFXToggleButton button, Label label){
        this.core = core;
        this.managerButton = button;
        this.managerLabel = label;
    }
    @Override
    public void run() {
        logger.info("Running");
        boolean failed = false;
        try {
            this.core.startup();
        }catch (UncheckedIOException e){
            failed = true;
            if(e.getCause() instanceof MalformedInputException){
                logger.error("Running failed because this file's charset doesn't adapt to this program.",e);
                Platform.runLater(()->
                        Alerter.alertException(DialogI18n.getTranslated(DialogI18n.FIREWALL_READING_FAILED_CHARSET),e));

            }else{
                logger.error("Running failed",e);
                Platform.runLater(()->
                        Alerter.alertException(DialogI18n.getTranslated(DialogI18n.FIREWALL_RUNNING_FAILED),e));
            }
        } catch (Exception e) {
            failed = true;
            logger.error("Running failed",e);
            Platform.runLater(()->
                    Alerter.alertException(DialogI18n.getTranslated(DialogI18n.FIREWALL_RUNNING_FAILED),e));
        }
        if(failed){
            Platform.runLater(() -> {
                this.managerButton.setSelected(false);
                this.managerLabel.setText(UII18n.getTranslated(UII18n.MAIN_Label_FIREWALL_FAILED));
                this.managerButton.setDisable(false);
            });
            this.exit();
            return;
        }
        logger.info("Start successfully");
        Platform.runLater(() -> {
            this.managerButton.setSelected(true);
            this.managerLabel.setText(UII18n.getTranslated(UII18n.MAIN_Label_FIREWALL_RUNNING));
            this.managerButton.setDisable(false);
        });
        this.loop();
        this.exit();
    }
    private void loop(){
        int loopTime =0;
        while (true){
            logger.trace("Looping %d",loopTime);
            loopTime++;
            if(Thread.interrupted()){
                return;
            }
            try{
                Thread.sleep(1000);
            }catch (InterruptedException e){
                return;
            }
        }
    }
    private void exit(){
        this.core.close();
        isRunning = false;
        logger.info("Closed");
    }
    public static ErrorCode runFirewallManager(FirewallCore core,MFXToggleButton button,Label label){
        if(thread != null){
            if(thread.isAlive()) {
                isRunning = true;
                return ErrorCode.ALREADY_RUNNING;
            }else{
                isRunning = false;
            }
        }
        if(!core.hasIPFile()) return ErrorCode.NO_IP_FILE;
        isRunning = true;
        thread = new FirewallThread(core,button,label);
        thread.setDaemon(true);
        thread.start();
        return ErrorCode.WELL;
    }
    public static FirewallCloseTask stopFirewallManager(){
        FirewallCloseTask closeTask = new FirewallCloseTask(thread);
        closeTask.valueProperty().addListener((observable, oldValue, newValue) -> {
            switch (newValue){
                case WELL, ALREADY_STOPPED -> isRunning = false;
            }
        });
        return closeTask;
    }

    public enum ErrorCode{
        WELL,
        ALREADY_RUNNING,
        NO_IP_FILE,
        STARTUP_ERROR,
        ALREADY_STOPPED,
        INTERRUPTED,
        STOPPING,
        UNKNOWN;
    }

    /**
     * 检查Firewall进程是否在运行中，并更新当前运行状态
     * @return 是否在运行
     */
    public static boolean isRunning(){
        if(thread == null){
            isRunning = false;
            return false;
        }
        if(thread.isAlive()){
            isRunning = true;
            return true;
        }
        isRunning = false;
        return isRunning;
    }
}
