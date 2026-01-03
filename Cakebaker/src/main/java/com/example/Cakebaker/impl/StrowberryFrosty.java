package com.example.Cakebaker.impl;

import com.example.Cakebaker.Frosting;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;


@Component
public class StrowberryFrosty implements Frosting {
    @Override
    public void getFrosting() {
        System.out.println("you get StrowBerry Frosty");
    }
}
