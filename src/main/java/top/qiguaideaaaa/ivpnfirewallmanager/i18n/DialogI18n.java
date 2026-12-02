package top.qiguaideaaaa.ivpnfirewallmanager.i18n;

import top.qiguaideaaaa.ivpnfirewallmanager.ui.UIResource;

import java.util.Locale;
import java.util.ResourceBundle;

public final class DialogI18n extends I18n {
    private static final String NAME = "DialogI18n";
    private static final DialogI18n self = new DialogI18n();
    private DialogI18n(){
        I18nManager.register(NAME,this);
    }
    /*
     * System Message
     */
    public static final String SYSTEM_STARTUP_ERROR="system.startup.error";
    public static final String SYSTEM_ALREADY_RUNNING = "system.already.running";
    public static final String SYSTEM_CLOSE_PROGRAM_HEADER ="system.close.program.header";
    public static final String SYSTEM_CLOSE_PROGRAM_CONTENT ="system.close.program.content";
    public static final String SYSTEM_MODULE_INIT_FAILED = "system.module.init.failed";
    /*
     *IVPN Firewall Message
     */
    public static final String FIREWALL_STARTUP_WARN = "firewall.startup.warn";
    public static final String FIREWALL_STARTUP_ERROR = "firewall.startup.error";
    public static final String FIREWALL_NO_CHOSEN_FILE = "firewall.no.chosen.file";
    public static final String FIREWALL_NO_ENOUGH_PERMISSION="firewall.no.enough.permission";
    public static final String FIREWALL_RUNNING_FAILED = "firewall.running.failed";
    public static final String FIREWALL_READING_FAILED_CHARSET="firewall.reading.failed.charset";
    public static final String FIREWALL_RUNNING_ERROR="firewall.running.error";
    public static final String FIREWALL_RUNNING_SET_FILE = "firewall.running.setFile";
    private static ResourceBundle bundle = ResourceBundle.getBundle(UIResource.DIALOG_LANG, I18nManager.getLocale());
    public static ResourceBundle getResourceBundle(){
        return bundle;
    }
    public static String getTranslated(String key){
        return bundle.getString(key);
    }
    public void updateBundleLocale(Locale newLocale){
        bundle = ResourceBundle.getBundle(UIResource.DIALOG_LANG,newLocale);
    }
}
