package com.siri.test1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {
    @RequestMapping("/hello")
    public String sayHi() {
        System.out.println("this is the code of dev2 sirisha");
        System.out.println("pratice of pull command sirisha");
        System.out.println("very strong  sirisha kasu");
        return "hello dev2 sirisha sirisha";

    }
}
