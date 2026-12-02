package top.qiguaideaaaa.ivpnfirewallmanager.connecthelper;

import top.qiguaideaaaa.ivpnfirewallmanager.i18n.I18n;
import top.qiguaideaaaa.ivpnfirewallmanager.i18n.I18nManager;
import top.qiguaideaaaa.ivpnfirewallmanager.ui.UIResource;

import java.util.Locale;
import java.util.ResourceBundle;

public class ConnectHelperI18n extends I18n {
    private static final String NAME = ConnectHelperI18n.class.getName();
    private static final ConnectHelperI18n self = new ConnectHelperI18n();
    private ConnectHelperI18n(){
        I18nManager.register(NAME,this);
    }
    public static final String CONNECT_HELPER_TITLE = "connect.helper.title";
    public static final String MAIN_MENU_SETTING_ITEM = "main.menu.setting.item";
    /*
     * Message
     */
    public static final String MESSAGE_CONNECTING = "message.connecting";
    public static final String MESSAGE_TESTING = "message.testing";
    public static final String MESSAGE_CONNECTED = "message.connected";
    public static final String MESSAGE_DISCONNECTED = "message.disconnected";
    public static final String MESSAGE_DISCONNECTING = "message.disconnecting";
    private static ResourceBundle bundle = ResourceBundle.getBundle(UIResource.CONNECT_HELPER_LANG, I18nManager.getLocale());
    public static ResourceBundle getResourceBundle(){
        return bundle;
    }
    public static String getTranslated(String key){
        return bundle.getString(key);
    }
    public void updateBundleLocale(Locale newLocale){
        bundle = ResourceBundle.getBundle(UIResource.CONNECT_HELPER_LANG,newLocale);
    }
}
