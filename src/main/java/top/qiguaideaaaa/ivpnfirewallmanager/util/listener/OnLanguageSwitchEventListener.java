package top.qiguaideaaaa.ivpnfirewallmanager.util.listener;

import top.qiguaideaaaa.ivpnfirewallmanager.i18n.Language;

import java.util.EventListener;

public interface OnLanguageSwitchEventListener extends EventListener {
    void onAction(Language newLanguage);
}
