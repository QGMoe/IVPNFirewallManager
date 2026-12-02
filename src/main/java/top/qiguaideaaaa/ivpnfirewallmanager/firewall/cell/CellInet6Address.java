package top.qiguaideaaaa.ivpnfirewallmanager.firewall.cell;

import top.qiguaideaaaa.base.network.IPTools;

import java.net.Inet6Address;

public class CellInet6Address extends CellInetAddress {
    public CellInet6Address(Inet6Address address) {
        super(address);
    }

    @Override
    public IPTools.IPType getIPType() {
        return IPTools.IPType.IPv6;
    }
}
