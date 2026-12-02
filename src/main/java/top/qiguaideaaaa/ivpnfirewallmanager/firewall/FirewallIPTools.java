package top.qiguaideaaaa.ivpnfirewallmanager.firewall;

import top.qiguaideaaaa.base.network.CIDR;
import top.qiguaideaaaa.ivpnfirewallmanager.firewall.cell.CellCIDR;
import top.qiguaideaaaa.ivpnfirewallmanager.firewall.cell.CellInetAddress;
import top.qiguaideaaaa.ivpnfirewallmanager.firewall.cell.FirewallCell;

public final class FirewallIPTools {
    private FirewallIPTools(){}
    public static String[] getRouteData(FirewallCell cell,String ipv4Gateway,String ipv4Mask,String ipv6Gateway,String ipv6Mask){
        String gateway = null;
        String address = null;
        String mask = null;
        if(cell instanceof CellInetAddress inetAddress){
            address = inetAddress.getHostAddress();
            switch (inetAddress.getIPType()) {
                case IPv4 -> {
                    gateway = ipv4Gateway;
                    mask = ipv4Mask;
                }
                case IPv6 -> {
                    gateway = ipv6Gateway;
                    mask = ipv6Mask;
                }
                default -> throw new IllegalArgumentException("Unknown IP type");
            }
        }else if(cell instanceof CellCIDR){
            CIDR cidr = ((CellCIDR) cell).getCidr();
            address = cidr.getHostAddress();
            mask = cidr.getMask();
            switch (cidr.getType()){
                case IPv4 -> gateway = ipv4Gateway;
                case IPv6 -> gateway = ipv6Gateway;
                default -> throw new IllegalArgumentException("Unknown IP type");
            }
        }
        return new String[]{address, mask, gateway};
    }
}
