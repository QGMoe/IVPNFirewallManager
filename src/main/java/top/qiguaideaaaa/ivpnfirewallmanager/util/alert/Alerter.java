package top.qiguaideaaaa.ivpnfirewallmanager.util.alert;

import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import top.qiguaideaaaa.ivpnfirewallmanager.i18n.DialogI18n;

public class Alerter {
    private Alerter(){};
    private static Stage stage;
    private static Pane grid;
    public static void createSimpleAlert(MFXAlert.MFXAlertType type,String header, String content){
        MFXAlert alert = new MFXAlert(type,stage,grid);
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.addButton(MFXButtonType.CONFIRM);
        alert.showDialog();
    }
    public static void alertNoChosenFile(){
        createSimpleAlert(
                MFXAlert.MFXAlertType.ERROR
                , DialogI18n.getTranslated(DialogI18n.FIREWALL_STARTUP_ERROR)
                , DialogI18n.getTranslated(DialogI18n.FIREWALL_NO_CHOSEN_FILE));
    }

    public static void alertNoAdminPermission(){
        createSimpleAlert(
                MFXAlert.MFXAlertType.WARNING,
                DialogI18n.getTranslated(DialogI18n.FIREWALL_STARTUP_WARN),
                DialogI18n.getTranslated(DialogI18n.FIREWALL_NO_ENOUGH_PERMISSION));
    }
    public static void alertAlreadyRunning(){
        createSimpleAlert(
                MFXAlert.MFXAlertType.ERROR,
                DialogI18n.getTranslated(DialogI18n.SYSTEM_STARTUP_ERROR),
                DialogI18n.getTranslated(DialogI18n.SYSTEM_ALREADY_RUNNING));
    }
    public static void alertCannotSetIPFileWhileRunning(){
        createSimpleAlert(
                MFXAlert.MFXAlertType.ERROR,
                DialogI18n.getTranslated(DialogI18n.FIREWALL_RUNNING_ERROR),
                DialogI18n.getTranslated(DialogI18n.FIREWALL_RUNNING_SET_FILE));
    }

    /**
     * 创建一个抛出错误的警告
     * @param title 标题
     * @param exception 抛出的错误
     */
    public static void alertException(String title,Throwable exception){
        if(exception == null) return;
        StackTraceElement[] elements = exception.getStackTrace();
        StringBuilder builder = new StringBuilder(exception.getClass().getName())
                .append(": ")
                .append(exception.getMessage())
                .append("\n");
        for(StackTraceElement e:elements){
            builder.append("at ")
                    .append(e.toString())
                    .append("\n");
        }
        createSimpleAlert(
                MFXAlert.MFXAlertType.ERROR,
                title,
                builder.toString());
    }

    /**
     * @return 用户是否想要关闭程序
     */
    public static boolean alertProgramExit(){
        MFXAlert alert = new MFXAlert(MFXAlert.MFXAlertType.WARNING,stage,grid);
        alert.setHeaderText(DialogI18n.getTranslated(DialogI18n.SYSTEM_CLOSE_PROGRAM_HEADER));
        alert.setContentText(DialogI18n.getTranslated(DialogI18n.SYSTEM_CLOSE_PROGRAM_CONTENT));
        alert.addButton(MFXButtonType.YES);
        alert.addButton(MFXButtonType.CANCEL);
        MFXButtonType result = alert.showAndWait();
        if(result == null){
            return false;
        }
        if(result == MFXButtonType.YES){
            return true;
        }
        return false;
    }

    public static void initialise(Stage st, Pane p){
        stage = st;
        grid = p;
    }
}
