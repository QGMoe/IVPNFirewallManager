package top.qiguaideaaaa.ivpnfirewallmanager.firewall;

import javafx.concurrent.Task;
import top.qiguaideaaaa.ivpnfirewallmanager.firewall.FirewallThread.ErrorCode;

public class FirewallCloseTask extends Task<ErrorCode> {
    private final FirewallThread thread;
    public FirewallCloseTask(FirewallThread threadToClose){
        this.thread = threadToClose;
    }

    @Override
    protected ErrorCode call() throws Exception {
        if(thread == null){
            return ErrorCode.ALREADY_STOPPED;
        }
        if(!thread.isAlive()){
            return ErrorCode.ALREADY_STOPPED;
        }
        updateValue(ErrorCode.STOPPING);
        this.thread.interrupt();
        try{
            thread.join();
        }catch (InterruptedException e){
            updateValue(ErrorCode.INTERRUPTED);
            throw e;
        }
        if(FirewallThread.isRunning()){
            return ErrorCode.UNKNOWN;
        }
        updateMessage("IVPN Firewall Succeed Close");
        return ErrorCode.WELL;
    }
}
