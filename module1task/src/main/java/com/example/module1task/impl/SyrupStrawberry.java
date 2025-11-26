package com.example.module1task.impl;

import com.example.module1task.Syrup;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;


@Component
@ConditionalOnProperty(name = "syrup.type", havingValue = "Strawberry")
public class SyrupStrawberry implements Syrup {


    @Override
    public void getSyrupType() {
        System.out.println("SyrupStrawberry");
    }
}
