package com.example.Cakebaker.impl;

import com.example.Cakebaker.Syrup;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class StrowberrySyrup implements Syrup {
    @Override
    public void getSyrup() {
        System.out.println("you get Stroberry Syrup");
    }
}
