package top.qiguaideaaaa.ivpnfirewallmanager.module;

import javafx.application.Platform;
import top.qiguaideaaaa.ivpnfirewallmanager.SystemLogManager;
import top.qiguaideaaaa.ivpnfirewallmanager.util.alert.Alerter;
import top.qiguaideaaaa.ivpnfirewallmanager.i18n.DialogI18n;
import top.qiguaideaaaa.log.logger.Logger;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;

public final class ModuleInitializer {
    private static final Logger logger = SystemLogManager.getLogger("ModuleInit");
    private ModuleInitializer() {}
    private static List<IFMModule> modules;
    public static Iterator<IFMModule> getModuleIterator(){
        return modules.iterator();
    }
    public static void stopAll(){
        for(IFMModule module:modules){
            try {
                module.stop();
            }catch (Exception e){
                logger.error("Stop Module %s Error",e,module.getIdenticalName());
            }
        }
    }
    public static void initialise(){
        try{
            modules = findServiceProviders();
            if(modules != null && !modules.isEmpty()){
                for(IFMModule module:modules){
                    try{
                        module.initialise();
                    }catch (Exception e){
                        logger.error("Initialise a module failed:",e);
                        Platform.runLater(()->
                                Alerter.alertException(DialogI18n.getTranslated(DialogI18n.SYSTEM_MODULE_INIT_FAILED),e));
                    }
                }
            }else{
                logger.info("No module found");
            }
        }catch (Exception e){
            logger.error("Unexpected Error:",e);
        }
    }
    private static List<IFMModule> findServiceProviders(){
        List<IFMModule> providers = new ArrayList<>();
        ServiceLoader<IFMModule> serviceLoader = ServiceLoader.load(IFMModule.class);
        Iterator<IFMModule> iterator = serviceLoader.iterator();
        while (iterator.hasNext()){
            try{
                IFMModule provider = iterator.next();
                providers.add(provider);
            }catch (Exception e){
                logger.warn("Can't initialise a provider:",e);
            }
        }
        return providers;
    }
}
