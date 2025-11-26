package com.example.module1task;


import org.springframework.stereotype.Component;

@Component
public class CakeBaker {

    private Frosting frosting;
    private Syrup syrup;


    public CakeBaker(Frosting frosting, Syrup syrup) {
        this.frosting = frosting;
        this.syrup = syrup;
    }

    public void cakeBake(){
       frosting.getFrostingType();
       syrup.getSyrupType();

    }
}
