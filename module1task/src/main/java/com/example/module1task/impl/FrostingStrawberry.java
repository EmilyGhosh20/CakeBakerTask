package com.example.module1task.impl;

import com.example.module1task.Frosting;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "frosting.type", havingValue = "Strawberry")
public class FrostingStrawberry implements Frosting {

    @Override
    public void getFrostingType() {
        System.out.println("FrostingStrawberry");
    }
}
