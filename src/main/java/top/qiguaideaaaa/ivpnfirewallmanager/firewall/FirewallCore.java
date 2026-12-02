package top.qiguaideaaaa.ivpnfirewallmanager.firewall;

import javafx.application.Platform;
import top.qiguaideaaaa.ivpnfirewallmanager.util.alert.Alerter;
import top.qiguaideaaaa.ivpnfirewallmanager.firewall.cell.FirewallCell;
import top.qiguaideaaaa.log.logger.Logger;
import top.qiguaideaaaa.base.win32.cmd.CommandRunner;

import java.io.*;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.util.Iterator;

public final class FirewallCore {
    public static final Logger logger = FirewallLogManager.getLogger();
    private File ipFile;
    private volatile boolean isRunning = false;
    private IPFileReader ipFileReader;
    private String defaultIPv4Gateway = "192.168.0.1";
    public static final String DEFAULT_IPV4_MASK = "255.255.255.255";
    public static final String DEFAULT_IPV6_MASK = "ffff:ffff:ffff:ffff:ffff:ffff:ffff:ffff";
    private String defaultIPv6Gateway = "fe80::1";

    static {
        logger.info("Firewall Core initialised");
    }
    public void startup() throws IOException {
        this.isRunning = true;
        logger.info("Startup");
        if(this.ipFileReader.getReadTimes() == 0) this.ipFileReader.read();
        this.setFirewallBypass();
        this.setRouteBypass();
    }
    public void close(){
        logger.info("Closing");
        this.cleanFirewallBypass();
        this.deleteRouteBypass();
        this.isRunning = false;
    }
    private void setFirewallBypass(){
        logger.info("Setting IVPN Firewall");
        StringBuilder IPList = new StringBuilder();
        Iterator<FirewallCell> iterator = ipFileReader.iterator();
        String appStr = "";
        while (iterator.hasNext()){
            IPList.append(appStr).append(iterator.next().getSettingString());
            appStr = ",";
        }
        CommandRunner runner = new CommandRunner("ivpn firewall -exceptions \""+IPList+"\"");
        runner.run();
    }
    private void cleanFirewallBypass(){
        logger.info("Cleaning IVPN Firewall");
        CommandRunner runner = new CommandRunner("ivpn firewall -exceptions \"\"");
        runner.run();
    }
    public void setDefaultIPv4Gateway(Inet4Address address){
        this.defaultIPv4Gateway = address.getHostAddress();
    }

    public void setDefaultIPv6Gateway(Inet6Address address) {
        this.defaultIPv6Gateway = address.getHostAddress();
    }

    private void setRouteBypass(){
        logger.info("Routing");
        Iterator<FirewallCell> iterator = ipFileReader.iterator();
        while (iterator.hasNext()){
            String[] routeData = FirewallIPTools.getRouteData(iterator.next(),defaultIPv4Gateway,DEFAULT_IPV4_MASK,defaultIPv6Gateway,DEFAULT_IPV6_MASK);
            if(routeData[2] == null) continue;
            if(!addRoute(routeData[0],routeData[1],routeData[2])){
                logger.warn("Add route %s failed",routeData[0]);
            }
        }
    }
    private void deleteRouteBypass(){
        logger.info("Cleaning Route Table");
        Iterator<FirewallCell> iterator = ipFileReader.iterator();
        while (iterator.hasNext()){
            String[] routeData = FirewallIPTools.getRouteData(iterator.next(),defaultIPv4Gateway,DEFAULT_IPV4_MASK,defaultIPv6Gateway,DEFAULT_IPV6_MASK);
            if(routeData[2] == null) continue;
            if(!deleteRoute(routeData[0],routeData[1],routeData[2])){
                logger.warn("Delete route %s failed",routeData[0]);
            }
        }
    }
    public boolean addRoute(String IP,String mask,String gateway){
        logger.debug("Add route %s %s %s",IP,mask,gateway);
        CommandRunner runner = new CommandRunner("route add "+IP+" mask "+mask+" "+gateway+" -p");
        runner.run();
        return runner.isSucceeded();
    }
    public boolean deleteRoute(String IP,String mask,String gateway){
        logger.debug("Delete route %s %s %s",IP,mask,gateway);
        CommandRunner runner = new CommandRunner("route delete "+IP+" mask "+mask+" "+gateway+" -p");
        runner.run();
        return runner.isSucceeded();
    }

    public void setIPFile(File newFile) throws IllegalStateException{
        if(isRunning){
            Platform.runLater(Alerter::alertCannotSetIPFileWhileRunning);
            throw new IllegalStateException("Can't set new IP file while running");
        }
        this.ipFile = newFile;
        this.ipFileReader = new IPFileReader(ipFile);
    }
    public boolean hasIPFile(){
        return this.ipFile != null && this.ipFileReader != null;
    }
    public boolean isRunning(){
        return this.isRunning;
    }
}
