package com.example.Cakebaker;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CakeBackery {

    private Frosting frosting;
    private Syrup syrup;

    @Autowired
    public void cakeBake(Frosting frosting, Syrup syrup){
        this.frosting = frosting;
        this.syrup = syrup;
    }

    public void cakeBake(){
       frosting.getFrosting();
       syrup.getSyrup();
    }
}
