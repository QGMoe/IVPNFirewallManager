package top.qiguaideaaaa.ivpnfirewallmanager.firewall.cell;

import top.qiguaideaaaa.base.network.IPTools;

import java.io.IOException;
import java.net.InetAddress;
import java.net.NetworkInterface;

public abstract class CellInetAddress extends FirewallCell{
    protected InetAddress address = null;
    public CellInetAddress(InetAddress address){
        this.address = address;
    }
    public InetAddress getInetAddress(){
        return this.address;
    }
    /**
     * 获取该Address的主机名
     * @return 主机名
     */
    public String getHostName(){
        return this.address.getHostName();
    }
    /**
     * 获取该Address的IP
     * @return IP
     */
    public String getHostAddress(){
        return this.address.getHostAddress();
    }
    /**
     * 获取该Address的IP
     * @return IP
     */
    public byte[] getAddress(){
        return this.address.getAddress();
    }

    /**
     * 该地址是否是回环地质
     * @return
     */
    public boolean isLoopbackAddress(){
        return this.address.isLoopbackAddress();
    }
    /**
     * 将该地址转换为String,包括主机名和对应的IP地址
     * @return
     */
    @Override
    public String toString(){
        return this.address.toString();
    }
    @Override
    public boolean equals(Object obj){
        return this.address.equals(obj);
    }
    /**
     * Ping该地址
     * @param timeout 超时时间
     * @return 是否可达
     * @throws IOException 当网络出现错误时
     */
    public boolean isReachable(int timeout) throws IOException {
        return this.address.isReachable(timeout);
    }
    public boolean isReachable(NetworkInterface netif,int ttl,int timeout) throws IOException {
        return this.address.isReachable(netif,ttl,timeout);
    }
    public String getCanonicalHostName(){
        return this.address.getCanonicalHostName();
    }

    @Override
    public String getSettingString() {
        return this.getHostAddress();
    }
    public abstract IPTools.IPType getIPType();

    /**
     * 该地址是否是本地地址
     * @return 如果是本地地址,返回true
     */
    public boolean isAnyLocalAddress(){
        return this.address.isAnyLocalAddress();
    }
}
