package org.example;

import org.example.springcore.ConnectionSettings;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        // ConnectionSettings cs =
             //   context.getBean("connectionSettings", ConnectionSettings.class);

        ConnectionSettings cs1 = (ConnectionSettings) context.getBean("connectionSettingsTemp");
        ConnectionSettings cs2 = context.getBean(ConnectionSettings.class);

        System.out.println(cs1.getConnectionName());
        System.out.println(cs2.getConnectionName());

        System.out.println("Bean Loaded Successfully");
    }
}