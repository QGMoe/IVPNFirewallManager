package top.qiguaideaaaa.ivpnfirewallmanager.firewall;

import top.qiguaideaaaa.base.network.CIDR;
import top.qiguaideaaaa.base.network.IPTools;
import top.qiguaideaaaa.ivpnfirewallmanager.firewall.cell.CellCIDR;
import top.qiguaideaaaa.ivpnfirewallmanager.firewall.cell.CellInet4Address;
import top.qiguaideaaaa.ivpnfirewallmanager.firewall.cell.CellInet6Address;
import top.qiguaideaaaa.ivpnfirewallmanager.firewall.cell.FirewallCell;
import top.qiguaideaaaa.log.logger.Logger;

import java.io.File;
import java.io.IOException;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;
import java.util.stream.Stream;

public final class IPFileReader {
    public static final String SUBSYSTEM_NAME = "File Reader";
    public static final int MAX_DOMAIN_LENGTH = 253;
    private static final Logger logger = FirewallLogManager.getLogger(SUBSYSTEM_NAME);
    private int readTimes = 0;
    private File fileToRead;
    private ArrayList<FirewallCell> addresses = new ArrayList<FirewallCell>();
    /**
     *
     * @param file A file
     * @exception IllegalArgumentException When the file isn't a file
     */
    public IPFileReader(File file){
        if(file.isDirectory()){
            throw new IllegalArgumentException();
        }
        this.fileToRead = file;
    }

    /**
     * 阅读文件
     * @throws IOException
     */
    public void read() throws IOException {
        logger.debug("Reading File");

        Stream<String> lines = Files.lines(Paths.get(fileToRead.getAbsolutePath()));

        lines.forEachOrdered(ele -> {
            if(ele == null) return;
            if(ele.trim().isEmpty()) return;
            if(ele.startsWith("#")){
                return;
            }
            ele = ele.split("#")[0];
            Stack<FirewallCell> cells = new Stack<FirewallCell>();
            try {
                if(CIDR.isCIDR(ele)>0){
                    cells.push(CellCIDR.getByString(ele));
                }else if(IPTools.isValidIPv4(ele)){
                    cells.push(new CellInet4Address((Inet4Address) InetAddress.getByName(ele)));
                }else if(IPTools.isValidIPv6(ele)){
                    cells.push(new CellInet6Address((Inet6Address) InetAddress.getByName(ele)));
                }else{
                    if(ele.length()>MAX_DOMAIN_LENGTH){
                        logger.warn("Domain \"%s\" will not be solved due to it's length",ele);
                        return;
                    }
                    InetAddress addresses[] = InetAddress.getAllByName(ele);
                    logger.info("solved %s :",ele);
                    for(InetAddress address:addresses){
                        logger.info(address.getHostAddress());
                        if(address instanceof Inet6Address){
                            cells.push(new CellInet6Address((Inet6Address) address));
                        }else{
                            cells.push(new CellInet4Address((Inet4Address) address));
                        }
                    }
                }
            } catch (UnknownHostException e) {
                logger.warn("can't solve host:%s",ele);
                return;
            }
            while(!cells.isEmpty()){
                this.addresses.add(cells.pop());
            }
        });
        logger.debug("File Reading Ended");
        this.readTimes++;
    }
    public int getReadTimes(){
        return this.readTimes;
    }

    public Iterator<FirewallCell> iterator(){
        return this.addresses.iterator();
    }
}
