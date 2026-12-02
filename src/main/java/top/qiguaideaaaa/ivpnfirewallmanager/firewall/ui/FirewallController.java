package top.qiguaideaaaa.ivpnfirewallmanager.firewall.ui;

import io.github.palexdev.materialfx.controls.MFXRectangleToggleNode;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.SubScene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import top.qiguaideaaaa.ivpnfirewallmanager.MainApplication;
import top.qiguaideaaaa.ivpnfirewallmanager.firewall.FirewallLogManager;
import top.qiguaideaaaa.ivpnfirewallmanager.ui.UIResource;
import top.qiguaideaaaa.log.LogLevel;
import top.qiguaideaaaa.log.logger.Logger;
import top.qiguaideaaaa.log.cell.TextLogCell;

import java.io.IOException;

public  class FirewallController {
    public static final String Firewall_WINDOW_TITLE = "Firewall Manager";
    public static final String SUBSYSTEM_NAME = "UI";
    private static final Logger logger = FirewallLogManager.getLogger(SUBSYSTEM_NAME);
    private static Stage stage = null;

    public static FirewallController controller;
    @FXML
    protected VBox testList;
    @FXML
    protected VBox toggleList;
    @FXML
    protected SubScene showScene;
    @FXML
    protected void onAction(){
        this.testList.getChildren().add(new TextLogCell(LogLevel.values()[(int) (Math.random()*5)],Math.random()+"\ngkdgs"){
            @Override
            public String toString() {
                System.out.println(this.getLogContent());
                System.out.println(this.getText());
                return Math.random()+"";
            }
        }.refresh());
    }

    public static void createAndShow() throws IOException {
        if(stage != null){
            if (!stage.isShowing()) {
                stage.show();
            }
            stage.requestFocus();
            return;
        }
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource(UIResource.FIREWALL_FXML));
        stage = new Stage();
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle(Firewall_WINDOW_TITLE);
        stage.setScene(scene);
        stage.show();
        controller = fxmlLoader.getController();
        add();
    }
    public static void add(){
        MFXRectangleToggleNode node = new MFXRectangleToggleNode("This");
        node.setOnAction(event -> logger.info("Clicked"));

        controller.toggleList.getChildren().add(node);
    }
}
