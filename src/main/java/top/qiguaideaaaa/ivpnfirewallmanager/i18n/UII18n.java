package top.qiguaideaaaa.ivpnfirewallmanager.i18n;

import top.qiguaideaaaa.ivpnfirewallmanager.MainApplication;
import top.qiguaideaaaa.ivpnfirewallmanager.ui.UIResource;

import java.util.Locale;
import java.util.ResourceBundle;

public final class UII18n extends I18n{
    private static final String NAME = "UII18n";
    private static final UII18n self = new UII18n();
    private UII18n(){
        I18nManager.register(NAME,this);
    }
    /*
     * Main Window
     */
    public static final String MAIN_TITLE = "main.title";
    public static final String MAIN_BUTTON_ipFileChooser = "main.button.ipFileChooser";
    public static final String MAIN_LABEL_ipFileLabel = "main.label.ipFileLabel";
    public static final String MAIN_Label_FIREWALL = "main.label.firewall";
    public static final String MAIN_Label_FIREWALL_STOPPING = "main.label.firewall.stopping";
    public static final String MAIN_Label_FIREWALL_RUNNING = "main.label.firewall.running";
    public static final String MAIN_Label_FIREWALL_LAUNCHING ="main.label.firewall.launching";
    public static final String MAIN_Label_FIREWALL_ERROR="main.label.firewall.error";
    public static final String MAIN_Label_FIREWALL_FAILED = "main.label.firewall.failed";
    public static final String MAIN_MENU_APP = "main.menu.app";
    public static final String MAIN_MENU_APP_EXIT = "main.menu.app.exit";
    public static final String MAIN_MENU_SETTING = "main.menu.setting";
    public static final String MAIN_MENU_SETTING_LANG = "main.menu.setting.lang";
    public static final String MAIN_MENU_SETTING_FIREWALL = "main.menu.setting.firewall";
    public static final String MAIN_MENU_HELP = "main.menu.help";
    public static final String MAIN_MENU_HELP_LOG = "main.menu.help.log";
    public static final String MAIN_MENU_HELP_ABOUT = "main.menu.help.about";
    /*
     * Log Window
     */
    public static final String LOG_TITLE = "log.title";
    public static final String LOG_MENU_SETTING = "log.menu.setting";
    public static final String LOG_MENU_SETTING_clearLog = "log.menu.setting.clearLog";
    public static final String LOG_MENU_LEVEL = "log.menu.logLevel";
    public static final String LOG_MENU_LEVEL_TRACE = "log.menu.logLevel.trace";
    public static final String LOG_MENU_LEVEL_DEBUG = "log.menu.logLevel.debug";
    public static final String LOG_MENU_LEVEL_INFORMATION = "log.menu.logLevel.information";
    public static final String LOG_MENU_LEVEL_WARN = "log.menu.logLevel.warn";
    public static final String LOG_MENU_LEVEL_ERROR = "log.menu.logLevel.error";
    public static final String LOG_MENU_PREFIX = "log.menu.logPrefix";
    public static final String LOG_MENU_PREFIX_LEVEL = "log.menu.logPrefix.level";
    /*
     * About Window
     */
    public static final String ABOUT_TITLE = "about.title";
    public static final String ABOUT_TEXT_VERSION = "about.text.version";
    public static final String ABOUT_TEXT_CREDITORS = "about.text.creditors";

    private static ResourceBundle bundle = ResourceBundle.getBundle(UIResource.UI_LANG, I18nManager.getLocale());
    public static ResourceBundle getResourceBundle(){
        return bundle;
    }
    public static String getTranslated(String key){
        return bundle.getString(key);
    }
    public void updateBundleLocale(Locale newLocale){
        bundle = ResourceBundle.getBundle(UIResource.UI_LANG,newLocale);
    }
}
