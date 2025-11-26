package com.example.module1task.impl;

import com.example.module1task.Frosting;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.sql.SQLOutput;

@Component
@ConditionalOnProperty(name = "frosting.type", havingValue = "Chocolate")
public class FrostingChocolate implements Frosting {

    @Override
    public void getFrostingType() {
        System.out.println("FrostingChocolate");
    }
}
