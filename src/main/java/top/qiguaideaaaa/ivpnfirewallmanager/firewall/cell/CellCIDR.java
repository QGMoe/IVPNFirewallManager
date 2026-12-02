package top.qiguaideaaaa.ivpnfirewallmanager.firewall.cell;

import top.qiguaideaaaa.base.network.CIDR;
import top.qiguaideaaaa.base.network.CIDR4;
import top.qiguaideaaaa.base.network.CIDR6;
import top.qiguaideaaaa.base.network.IPTools;

import java.net.UnknownHostException;

public abstract class CellCIDR extends FirewallCell {
    protected final CIDR cidr;

    protected CellCIDR(CIDR cidr) {
        this.cidr = cidr;
    }

    /**
     * 转换一个合法的字符串为CellCIDR对象
     * @param cidr 一个字符串的CIDR
     * @return CellCIDR对象
     */
    public static CellCIDR getByString(String cidr) throws UnknownHostException {
        CIDR tmpCidr = CIDR.getByString(cidr);
        if(tmpCidr.getType() == IPTools.IPType.IPv4) return new CellCIDR4((CIDR4) tmpCidr);
        else return new CellCIDR6((CIDR6) tmpCidr);
    }
    public CIDR getCidr(){
        return this.cidr;
    }
    @Override
    public String getSettingString() {
        return cidr.getHostAddress() + "/" + cidr.getPrefixLength();
    }

    @Override
    public String toString() {
        return this.getSettingString();
    }
}
