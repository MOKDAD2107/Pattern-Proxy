package proxy;

import service.Iservice;
import service.ServiceImpl;

import java.util.HashMap;
import java.util.Map;

public class ProxyCache implements Iservice {
    private ServiceImpl service = new ServiceImpl();
    private Map<Integer, Double> cache = new HashMap<>();

    @Override
    public double comupute(int t) {
        if (!cache.containsKey(t)) {
            double res = service.comupute(t);
            cache.put(t, res);
            return res;
        } else {
            return cache.get(t);
        }
    }
}