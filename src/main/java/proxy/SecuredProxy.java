package proxy;

import service.Iservice;

public class SecuredProxy implements Iservice {
    private Iservice target;
    private String password;

    @Override
    public double comupute(int t) {
        if (password=="1234"){
            return target.comupute(t);
        }else {
            throw new RuntimeException("Not Authorized");
        }
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setTarget(Iservice target) {
        this.target = target;
    }
}
