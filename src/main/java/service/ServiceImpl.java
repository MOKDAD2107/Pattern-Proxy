package service;

public class ServiceImpl implements Iservice{
    @Override
    public double comupute(int t) {
        System.out.println("computing.......");
        return Math.cos(t*Math.PI/180)*Math.sin(t*t);
    }
}
