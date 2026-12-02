module top.qiguaideaaaa.ivpnfirewallmanager {
    uses top.qiguaideaaaa.ivpnfirewallmanager.module.IFMModule;
    provides top.qiguaideaaaa.ivpnfirewallmanager.module.IFMModule with top.qiguaideaaaa.ivpnfirewallmanager.connecthelper.ConnectHelperCore;
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires MaterialFX;
    requires fr.brouillard.oss.cssfx;
    requires com.sun.jna;
    requires com.sun.jna.platform;
    requires top.qiguaideaaaa.log.qiguailogger;
    requires QiguaiBase;

    opens top.qiguaideaaaa.ivpnfirewallmanager to javafx.fxml;
    exports top.qiguaideaaaa.ivpnfirewallmanager;
    exports top.qiguaideaaaa.ivpnfirewallmanager.ui;
    exports top.qiguaideaaaa.ivpnfirewallmanager.firewall;
    exports top.qiguaideaaaa.ivpnfirewallmanager.util.alert;
    opens top.qiguaideaaaa.ivpnfirewallmanager.ui to javafx.fxml;
    exports top.qiguaideaaaa.ivpnfirewallmanager.firewall.ui;
    opens top.qiguaideaaaa.ivpnfirewallmanager.firewall.ui to javafx.fxml;
    exports top.qiguaideaaaa.ivpnfirewallmanager.i18n;
    opens top.qiguaideaaaa.ivpnfirewallmanager.i18n to javafx.fxml;
    exports top.qiguaideaaaa.ivpnfirewallmanager.connecthelper;
    opens top.qiguaideaaaa.ivpnfirewallmanager.connecthelper to javafx.fxml;
    exports top.qiguaideaaaa.ivpnfirewallmanager.exception;
    exports top.qiguaideaaaa.ivpnfirewallmanager.util.listener;
    opens top.qiguaideaaaa.ivpnfirewallmanager.util.listener to javafx.fxml;
    opens top.qiguaideaaaa.ivpnfirewallmanager.log;
    exports top.qiguaideaaaa.ivpnfirewallmanager.log;
}