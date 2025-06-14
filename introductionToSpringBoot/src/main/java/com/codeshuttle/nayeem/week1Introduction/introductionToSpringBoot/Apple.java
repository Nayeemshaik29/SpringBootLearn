package com.codeshuttle.nayeem.week1Introduction.introductionToSpringBoot;


import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class Apple {
    void eatApple()
    {
        System.out.println("I am eating the apple");
    }

    @PostConstruct
    void runbeforetheappleused()
    {
        System.out.println("before apple");
    }
    @PreDestroy
    void callthisbeforedestroy()
    {
        System.out.println("before destroy");
    }
}
