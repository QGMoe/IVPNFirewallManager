package top.qiguaideaaaa.ivpnfirewallmanager.log;

import top.qiguaideaaaa.log.logger.UILogger;
import top.qiguaideaaaa.log.factory.ICoreLoggerFactory;
import top.qiguaideaaaa.log.logger.BasicLogger;
import top.qiguaideaaaa.log.panel.LogPanel;
import top.qiguaideaaaa.log.prefix.SystemLogPrefix;

public class UICoreLoggerFactory implements ICoreLoggerFactory {
    @Override
    public BasicLogger getCoreLogger(LogPanel logPanel, String systemName) {
        return new UILogger(logPanel,new SystemLogPrefix(systemName));
    }
}
