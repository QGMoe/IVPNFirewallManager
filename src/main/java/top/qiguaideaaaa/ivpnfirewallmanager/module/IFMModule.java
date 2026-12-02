package top.qiguaideaaaa.ivpnfirewallmanager.module;

public interface IFMModule {
    void initialise();
    void stop() throws Exception;
    String getIdenticalName();
}
