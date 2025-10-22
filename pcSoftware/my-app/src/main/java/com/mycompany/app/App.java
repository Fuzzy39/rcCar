package com.mycompany.app;

import net.java.games.input.*;


/**
 * whatever?
 */
public class App 
{

    public static void main(String[] args) 
    {
        System.out.println("Hello World!");

        Controller[] controllers = ControllerEnvironment.getDefaultEnvironment().getControllers();
        System.out.println(controllers.length+" controllers:");
        for(Controller cont : controllers)
        {
            System.out.println(cont.getType().toString());
        }
    }
}
