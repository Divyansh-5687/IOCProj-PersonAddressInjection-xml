package com.nt.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.nt.person.Person;


public class MainApp {
    public static void main(String[] args) {
        // Load Spring context
    	  ApplicationContext ctx =
                  new ClassPathXmlApplicationContext("com/nt/cfgs/ApplicationContext.xml");

        // Get Person bean
    	  Person person = ctx.getBean("person", Person.class);

        // Call method
        person.displayInfo();
    }
}