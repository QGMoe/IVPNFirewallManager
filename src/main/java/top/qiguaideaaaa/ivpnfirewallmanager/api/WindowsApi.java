package top.qiguaideaaaa.ivpnfirewallmanager.api;

import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import top.qiguaideaaaa.ivpnfirewallmanager.ui.ControllerManager;
import top.qiguaideaaaa.ivpnfirewallmanager.ui.MainController;

/**
 * 对于UI控件的API
 */
public final class WindowsApi{
    private WindowsApi(){};

    /**
     * 添加一个MenuItem到主页面的Setting目录里
     * @param menuText 添加的按钮显示的文本
     * @return 添加的MenuItem
     */
    public static MenuItem addEntryMenuToSetting(final String menuText){
        final MainController controller = ControllerManager.getController(MainController.CONTROLLER_NAME);
        if(controller == null) throw new IllegalStateException("No Window Controller found");
        final Menu menuSetting = controller.getMenuSetting();
        MenuItem item = new MenuItem(menuText);
        menuSetting.getItems().add(item);
        return item;
    }
}
