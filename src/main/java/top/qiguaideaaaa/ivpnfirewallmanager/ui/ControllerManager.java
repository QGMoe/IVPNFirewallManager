package top.qiguaideaaaa.ivpnfirewallmanager.ui;

import top.qiguaideaaaa.ivpnfirewallmanager.SystemLogManager;
import top.qiguaideaaaa.log.logger.Logger;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public final class ControllerManager{
    private static final String SUBSYSTEM_NAME = "Controller Manager";
    private static final Logger logger = SystemLogManager.getLogger(SUBSYSTEM_NAME);
    private static final HashMap<String,UIController> controllers = new HashMap<>();

    public static Iterator<Map.Entry<String,UIController>> getEntrySetIterator(){
        return controllers.entrySet().iterator();
    }
    public static Iterator<UIController> getControllerSetIterator(){
        return controllers.values().iterator();
    }

    public static void register(String name,UIController controller){
        if(controller == null) return;
        if(name == null) return;
        if(name.trim().isEmpty()) return;
        UIController old = controllers.put(name,controller);
        if(old != null){
            logger.warn("Controller %s has been replaced, old controller hash is %d.",name,old.hashCode());
        }
    }
    @SuppressWarnings("unchecked")
    public static <T extends UIController> T getController(String name){
        return (T) controllers.get(name);
    }
}
