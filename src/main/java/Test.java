import controllers.Client;
import proxy.ProxyCache;
import proxy.SecuredProxy;
import service.Iservice;
import service.ServiceImpl;

public class Test {
    public static void main(String[] args) {
        //Iservice service = new ServiceImpl();
        Iservice proxy =new ProxyCache();
        //Iservice service = new ServiceImpl();
        var serviceProxy = new SecuredProxy();
        serviceProxy.setPassword("1234");
        serviceProxy.setTarget(proxy);
        Client client = new Client();
        client.setService(serviceProxy);
        System.out.println("Resultat :"+client.perform(26));
        System.out.println("Resultat :"+client.perform(26));
        System.out.println("Resultat :"+client.perform(26));
    }
}
