package io.github.fuzzy39.carControl;

// Jinput
import net.java.games.input.*;

import javax.swing.Action;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
// javafx
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Main extends Application
{

    private Controller controller;

    @Override
    public void start(Stage stage) 
    {
        controller = getController();

         Label l = new Label("Controller not connected.");

        if(controller != null)
        {
           l.setText("Controller: "+controller.getName());
        }

        Scene scene = new Scene(new StackPane(l), 640, 480);
        stage.setScene(scene);
        stage.show();




        // test code
        Timeline repeatingTask = new Timeline(
                new KeyFrame(Duration.seconds(.05),
                (ActionEvent e)->{test();} 
            ));

        repeatingTask.setCycleCount(Timeline.INDEFINITE);

        if(controller!=null)
        {
            repeatingTask.play();
        }

    }

    public static void main(String[] args) 
    {
        Controller[] controllers = ControllerEnvironment.getDefaultEnvironment().getControllers();
        System.out.println(controllers.length);
        launch();
    }

    private void test()
    {
        // for(Component comp : controller.getComponents())
        // {
        // 	System.out.println(comp.getName());
        // }
        
       
        if(!controller.poll()){ return; }
        
        EventQueue queue = controller.getEventQueue();

        // Create an event object for the underlying plugin to populate 
        Event event = new Event();

        // For each object in the queue 
        while (queue.getNextEvent(event)) 
        {
            if(event.getComponent().isAnalog()) {continue;}

            System.out.println(event.getComponent().getName()+": has been " + (event.getValue()==0f?"released.":"pressed." ));
        }
        //System.out.println("Loop iter. Y axis value:"+controller.getComponents()[0].getPollData());


    }

    private Controller getController()
    {
        Controller[] controllers = ControllerEnvironment.getDefaultEnvironment().getControllers();

        //System.out.println(controllers.length+" controllers:");
        for(Controller cont : controllers)
        {
            //System.out.println(cont.getName()+" | "+cont.getType().toString());
            if(cont.getType()== Controller.Type.GAMEPAD || cont.getType() == Controller.Type.STICK)
            {
                return cont;
            }
        }

        return null;
    }

}