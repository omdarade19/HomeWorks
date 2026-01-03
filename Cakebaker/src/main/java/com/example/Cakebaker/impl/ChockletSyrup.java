package com.example.Cakebaker.impl;

import com.example.Cakebaker.Syrup;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;


@Component
public class ChockletSyrup implements Syrup {
    @Override
    public void getSyrup() {
        System.out.println("you get Choclet Syrup");
    }
}
