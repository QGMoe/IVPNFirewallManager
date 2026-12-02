package top.qiguaideaaaa.ivpnfirewallmanager.connecthelper;

import javafx.scene.input.MouseEvent;
import top.qiguaideaaaa.base.win32.cmd.CommandRunner;
import top.qiguaideaaaa.log.LogLevel;
import top.qiguaideaaaa.log.logger.Logger;

public class ConnectHelperThread extends Thread{
    private static final Logger logger = ConnectHelperLogManager.getLogger("Thread");
    private final HelperController controller;
    private final ConnectHelperCore core;
    private volatile boolean exit = false;
    ConnectHelperThread(ConnectHelperCore core,HelperController controller){
        this.core = core;
        this.controller = controller;
    }

    @Override
    public void run() {
        /*
        controller.connectButton.setOnMouseReleased(this::connect);
        while (!exit){
            IVPNStatus status = getIVPNStatus();
            if(status != null && core.setConnectionStatus(status)){
                logger.info("Updated Status:%s",status.name());
                if(core.getConnectionTask() == null || !core.getConnectionTask().isRunning()){
                    controller.connectButton.setText(status.getStatusText());
                    switch (status){
                        case CONNECTED ->{
                            controller.connectButton.setSelected(true);
                            controller.connectButton.setDisable(false);
                        }
                        case DISCONNECTED -> {
                            controller.connectButton.setSelected(false);
                            controller.connectButton.setDisable(false);
                        }
                        case CONNECTING,DISCONNECTING -> {
                            controller.connectButton.setDisable(true);
                            controller.connectButton.setSelected(true);
                        }
                    }
                }
            }
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                this.exit();
            }
        }
        logger.info("Exited");
        */
    }

    private void connect(MouseEvent event){
        /*
        if(!controller.connectButton.isSelected()){
            IVPNConnectionTask helper = core.connect();
            if(helper == null) return;
            controller.connectButton.disableProperty().bind(helper.valueProperty());
            controller.connectButton.textProperty().bind(helper.messageProperty());
            helper.setOnSucceeded(value -> core.setConnectionStatus(IVPNStatus.CONNECTED));
            Thread thread = new Thread(helper);
            thread.start();
        }
        */
    }
    private static IVPNStatus getIVPNStatus(){
        CommandRunner runner = new CommandRunner("ivpn status");
        runner.setRecordLogLevel(LogLevel.TRACE);
        runner.run();
        String result = runner.getResult();
        if(!runner.isSucceeded()){
            logger.error("Couldn't get status because running command failed.");
            return null;
        }
        for(IVPNStatus status:IVPNStatus.values()){
            if(result.contains(status.name())){
                return status;
            }
        }
        logger.error("Couldn't get status because no valid status found.");
        return null;
    }

    public void exit(){
        this.exit = true;
    }
}
