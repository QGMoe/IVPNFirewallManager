package top.qiguaideaaaa.ivpnfirewallmanager.util.alert;

import io.github.palexdev.materialfx.controls.MFXButton;
import static top.qiguaideaaaa.ivpnfirewallmanager.i18n.DialogI18n.getResourceBundle;

public final class MFXButtonType {
    public static final MFXButtonType APPLY = new MFXButtonType("dialog.button.apply");
    public static final MFXButtonType CANCEL = new MFXButtonType("dialog.button.cancel");
    public static final MFXButtonType OK = new MFXButtonType("dialog.button.ok");
    public static final MFXButtonType YES = new MFXButtonType("dialog.button.yes");
    public static final MFXButtonType NO = new MFXButtonType("dialog.button.no");
    public static final MFXButtonType CONFIRM = new MFXButtonType("dialog.button.confirm");
    private final String key;
    private final String text;
    private MFXButtonType(String key){
        this(key,null);
    }
    private MFXButtonType(String key, String text){
        this.key = key;
        this.text = text;
    }
    public String getText(){
        if(text == null && key != null){
            return getResourceBundle().getString(key);
        }else{
            return text;
        }
    }
    public MFXButton getButton() {
        return new MFXButton(this.getText());
    }
}
