package top.qiguaideaaaa.ivpnfirewallmanager.util.alert;

import io.github.palexdev.materialfx.controls.MFXButton;
import io.github.palexdev.materialfx.dialogs.*;
import io.github.palexdev.materialfx.enums.ScrimPriority;
import io.github.palexdev.mfxresources.fonts.MFXFontIcon;
import javafx.scene.Node;
import javafx.scene.layout.Pane;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class MFXAlert{
    public static final int ICON_SIZE = 18;
    private final MFXGenericDialog dialogContent;
    private final MFXStageDialog dialog;
    private MFXButtonType result = null;

    public MFXAlert(MFXAlertType type, Stage owner, Pane ownerNode){
        dialogContent = type.method.getBuilder()
                .setHeaderIcon(type.icon)
                .makeScrollable(true)
                .get();
        dialogContent.setPrefSize(600,500);
        dialog = MFXGenericDialogBuilder.build(dialogContent)
                .toStageDialogBuilder()
                .initOwner(owner)
                .initModality(Modality.APPLICATION_MODAL)
                .setOwnerNode(ownerNode)
                .setDraggable(true)
                .setScrimPriority(ScrimPriority.WINDOW)
                .setScrimOwner(false)
                .setAlwaysOnTop(false)
                .setTitle(type.name())
                .get();
    }
    public void showDialog(){
        this.dialog.showDialog();
    }
    public MFXButtonType showAndWait(){
        dialog.showAndWait();
        return this.result;
    }
    public void setShowClose(boolean showClose){
        this.dialogContent.setShowClose(showClose);
    }
    public void setShowMinimize(boolean showMinimize){
        this.dialogContent.setShowMinimize(showMinimize);
    }
    public void setShowAlwaysOnTop(boolean showAlwaysOnTop){
        this.dialogContent.setShowAlwaysOnTop(showAlwaysOnTop);
    }
    public void setContentText(String contentText){
        this.dialogContent.setContentText(contentText);
    }
    public void setHeaderText(String headerText){
        this.dialogContent.setHeaderText(headerText);
    }
    public void setMaxSize(double maxWidth,double maxHeight){
        this.dialogContent.setMaxSize(maxWidth,maxHeight);
        dialog.setMaxHeight(maxHeight);
        dialog.setMaxWidth(maxWidth);
    }
    public void addActions(Node... actions){
        this.dialogContent.addActions(actions);
    }
    public void addButton(MFXButtonType buttonType){
        MFXButton button = buttonType.getButton();
        button.setOnAction(event -> {
            setResult(buttonType);
            dialog.close();
        });
        this.dialogContent.addActions(button);
    }
    public MFXButtonType getResult(){
        return this.result;
    }
    protected void setResult(MFXButtonType type){
        this.result = type;
    }

    public enum MFXAlertType{
        GENERIC(null, MFXGenericDialogBuilder::new),
        INFORMATION(new MFXFontIcon("fas-circle-info", ICON_SIZE), MFXDialogs::info),
        WARNING(new MFXFontIcon("fas-circle-exclamation",ICON_SIZE),MFXDialogs::warn),
        ERROR(new MFXFontIcon("fas-circle-xmark",ICON_SIZE),MFXDialogs::error);
        public final MFXFontIcon icon;
        public final BuilderCreate method;

        MFXAlertType(MFXFontIcon icon, BuilderCreate method) {
            this.icon = icon;
            this.method = method;
        }
        public interface BuilderCreate{
            MFXGenericDialogBuilder getBuilder();
        }
    }
}
