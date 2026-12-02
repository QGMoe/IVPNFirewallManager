package top.qiguaideaaaa.ivpnfirewallmanager.connecthelper;

public enum IVPNStatus {
    DISCONNECTED(ConnectHelperI18n.MESSAGE_DISCONNECTED),
    CONNECTING(ConnectHelperI18n.MESSAGE_CONNECTING),
    CONNECTED(ConnectHelperI18n.MESSAGE_CONNECTED),
    DISCONNECTING(ConnectHelperI18n.MESSAGE_DISCONNECTING);
    public final String key;

    IVPNStatus(String key) {
        this.key = key;
    }

    public String getStatusText(){
        return ConnectHelperI18n.getTranslated(key);
    }
}
