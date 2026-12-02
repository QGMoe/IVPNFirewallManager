package top.qiguaideaaaa.ivpnfirewallmanager.firewall.cell;

import top.qiguaideaaaa.base.network.IPTools;

import java.net.Inet4Address;

public class CellInet4Address extends CellInetAddress {
    public CellInet4Address(Inet4Address address) {
        super(address);
    }

    @Override
    public IPTools.IPType getIPType() {
        return IPTools.IPType.IPv4;
    }
}
