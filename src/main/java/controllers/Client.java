package controllers;

import service.Iservice;

public class Client  {
   private Iservice service;
   public double perform(int temp){
       return service.comupute(temp);
   }

    public void setService(Iservice service) {
        this.service = service;
    }
}
