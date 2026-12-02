package top.qiguaideaaaa.ivpnfirewallmanager.firewall.cell;

public abstract class FirewallCell {
    protected String region = "";
    public void setRegion(String newRegion){
        if(newRegion.trim().isEmpty()) return;
        this.region = newRegion;
    }
    public String getRegion(){
        return this.region;
    }
    public abstract String getSettingString();

    @Override
    public String toString() {
        return this.getSettingString();
    }
}
