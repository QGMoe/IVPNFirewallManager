package top.qiguaideaaaa.ivpnfirewallmanager.connecthelper;

import top.qiguaideaaaa.log.logger.Logger;
import top.qiguaideaaaa.log.logger.redirect.RedirectPrefixLogger;
import top.qiguaideaaaa.log.factory.LoggerFactory;
import top.qiguaideaaaa.log.logger.redirect.RedirectReadOnlyLogger;
import top.qiguaideaaaa.log.prefix.LogPrefix;
import top.qiguaideaaaa.log.prefix.SystemLogPrefix;

public class ConnectHelperLogManager {
    public static final String SYSTEM_NAME = "ConnectHelper";
    private static final Logger logger = LoggerFactory.getLogger(SYSTEM_NAME);
    private static final SystemLogPrefix systemLogPrefix;
    static {
        LogPrefix prefix = logger.getLogPrefix();
        if(prefix instanceof SystemLogPrefix){
            systemLogPrefix = (SystemLogPrefix) prefix;
        }else systemLogPrefix = new SystemLogPrefix(SYSTEM_NAME);
    }
    private ConnectHelperLogManager(){}
    public static Logger getLogger(String subSystem){
        return new RedirectReadOnlyLogger(logger,systemLogPrefix.getSubSystemPrefix(subSystem));
    }
    public static Logger getLogger(){
        return logger;
    }
}
