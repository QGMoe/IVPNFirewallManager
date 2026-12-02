package top.qiguaideaaaa.ivpnfirewallmanager.i18n;

import javafx.application.Platform;
import javafx.scene.control.Menu;
import javafx.scene.control.RadioMenuItem;
import top.qiguaideaaaa.ivpnfirewallmanager.SystemLogManager;
import top.qiguaideaaaa.ivpnfirewallmanager.ui.ControllerManager;
import top.qiguaideaaaa.ivpnfirewallmanager.ui.UIController;
import top.qiguaideaaaa.ivpnfirewallmanager.util.listener.OnLanguageSwitchEventListener;
import top.qiguaideaaaa.log.logger.Logger;

import java.util.*;

public final class I18nManager {
    private static Locale locale = Locale.getDefault();
    private static final Logger logger = SystemLogManager.getLogger("I18N");
    private static final HashMap<String, I18n> i18ns = new HashMap<>();
    private static Menu languageChooseMenu;
    private static final HashMap<Language, RadioMenuItem> languageMenus = new HashMap<>();
    private static final Language[] languages = {
            new Language("English (United States)",null,"en","US"),
            new Language("English (United Kingdom)",null,"en","GB"),
            new Language("Simplified Chinese","简体中文","zh","CN"),
            new Language("Traditional Chinese","繁體中文","zh","TW")
    };
    private I18nManager(){}
    public static void setLanguageChooseMenu(Menu chooseMenu){
        languageChooseMenu = chooseMenu;
    }
    public static void initialise(){
        boolean foundLanguage =false;
        for(Language language:languages){
            RadioMenuItem menuItem = new RadioMenuItem();
            if(language.localiseName == null) menuItem.setText(language.englishName);
            else menuItem.setText(language.localiseName);
            if(Objects.equals(locale.getLanguage(), language.id) && Objects.equals(locale.getCountry(), language.country)){
                menuItem.setSelected(true);
                foundLanguage = true;
            }
            menuItem.setOnAction(event -> {
                logger.trace("now clicked %s and %b",menuItem.getText(),menuItem.isSelected());
                if(!menuItem.isSelected()){
                    menuItem.setSelected(true);
                    return;
                }
                setLanguage(language);
            });
            languageMenus.put(language,menuItem);
            languageChooseMenu.getItems().add(menuItem);
        }
        if(!foundLanguage){
            languageMenus.get(languages[0]).setSelected(true);
        }
    }
    public static void register(String name,I18n i18n){
        if(name == null) return;
        if(i18n == null) return;
        if(name.trim().isEmpty()) return;
        i18ns.put(name,i18n);
    }
    public static Locale getLocale(){
        return locale;
    }
    public static void setLanguage(Language language){
        if(language == null) return;
        if(languageMenus.get(language) == null){
            logger.error("Unsupported Language");
            return;
        }
        for(Language innerLang : languages){
            RadioMenuItem radioMenuItem = languageMenus.get(innerLang);
            radioMenuItem.setSelected(false);
        }
        setLocale(new Locale(language.id,language.country));
        RadioMenuItem item = languageMenus.get(language);
        item.setSelected(true);
        logger.info("Language set %s%s (%s-%s)",
                (language.localiseName==null)?language.englishName:language.localiseName,
                (language.localiseName==null)?"":new StringBuilder("(").append(language.englishName).append(")"),
                language.id,
                language.country);
        languageSwitchListeners.forEach(listener ->{
            listener.onAction(language);
        });
    }
    /*
     * Event Area
     */
    private static final ArrayList<OnLanguageSwitchEventListener> languageSwitchListeners = new ArrayList<>();
    public static void addOnLanguageSwitchListener(OnLanguageSwitchEventListener e){
        if(e == null) return;
        languageSwitchListeners.add(e);
    }
    /*
     * Private Area
     */
    private static void setLocale(Locale newLocale){
        if(newLocale ==null) return;
        locale = newLocale;
        for (I18n i18n : i18ns.values()) {
            i18n.updateBundleLocale(newLocale);
        }
        refreshUI();
    }
    private static void refreshUI(){
        Platform.runLater(()->{
            Iterator<UIController> iterator = ControllerManager.getControllerSetIterator();
            while (iterator.hasNext()){
                iterator.next().refreshI18n();
            }
        });
    }
}
