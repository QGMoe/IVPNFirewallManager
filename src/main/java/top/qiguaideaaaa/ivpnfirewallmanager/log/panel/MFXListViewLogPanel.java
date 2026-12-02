package top.qiguaideaaaa.ivpnfirewallmanager.log.panel;

import io.github.palexdev.materialfx.controls.base.AbstractMFXListView;
import io.github.palexdev.materialfx.controls.cell.MFXListCell;
import javafx.application.Platform;
import top.qiguaideaaaa.log.LogLevel;
import top.qiguaideaaaa.log.cell.LogCell;
import top.qiguaideaaaa.log.list.LogList;
import top.qiguaideaaaa.log.panel.javafx.JavaFXUILogPanel;

public class MFXListViewLogPanel extends JavaFXUILogPanel<AbstractMFXListView<LogCell, MFXListCell<LogCell>>> {

    public MFXListViewLogPanel(LogList list) {
        super(list);
    }

    public MFXListViewLogPanel(LogList list, AbstractMFXListView<LogCell, MFXListCell<LogCell>> listView) {
        super(list,listView);
    }


    @Override
    public boolean add(LogCell cell) {
        if(!super.add(cell)){
            return false;
        }
        if(this.isReadyToDisplay()) {
            Platform.runLater(() -> {
                this.panel.getItems().add(cell);
            });
        }
        return true;
    }

    @Override
    public void clear() {
        this.logList.clear();
        if(!this.isReadyToDisplay()) return;
        Platform.runLater(() -> {
             this.panel.getItems().clear();
        });
    }

    @Override
    public void repaint(LogLevel recordLogLevel) {
        if(!this.isReadyToDisplay()) return;
        Platform.runLater(() -> {
            panel.getItems().clear();
            for(LogCell cell: logList){
                if(cell.shouldSave(recordLogLevel)){
                    cell.hideLogPrefixes(this.getHidePrefixTypes());
                    cell.displayLogPrefixes(this.getDisplayPrefixTypes());
                    cell.refresh();
                    panel.getItems().add(cell);
                }
            }
        });
    }
}
