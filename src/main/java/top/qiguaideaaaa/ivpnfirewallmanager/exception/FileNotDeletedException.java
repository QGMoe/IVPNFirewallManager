package top.qiguaideaaaa.ivpnfirewallmanager.exception;

import java.io.File;

public class FileNotDeletedException extends RuntimeException{
    private final File file;
    public FileNotDeletedException(File file){
        this.file = file;
    }
    public FileNotDeletedException(String msg,File file){
        super(msg);
        this.file = file;
    }

    public File getFile() {
        return file;
    }
}
