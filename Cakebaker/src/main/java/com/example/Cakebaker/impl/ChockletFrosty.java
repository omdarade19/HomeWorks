package com.example.Cakebaker.impl;

import com.example.Cakebaker.Frosting;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class ChockletFrosty implements Frosting {
    @Override
    public void getFrosting() {
        System.out.println("you get Chocklet Frosty");
    }
}
