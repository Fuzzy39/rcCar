package io.github.fuzzy39.carControl;

// Jinput
import net.java.games.input.*;

import java.io.IOException;

import javax.swing.Action;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
// javafx
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Main extends Application
{

    private InputDevice inputDevice = null;
    Label l;
    
    public static void main(String[] args) 
    {
        launch();
    }


    @Override
    public void start(Stage stage) 
    {

        // default text.
        l = new Label("Controller Not Connected.");
        Canvas canvas = new Canvas(250,250);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        gc.setFill(Color.BLUE);
        gc.fillRect(75,75,100,100);
       
         // Try to aquire a controller.
        tryGetController();
       

        Scene scene = new Scene(new VBox(l, canvas), 640, 480);
        stage.setScene(scene);
        stage.show();




        // test code
        Timeline repeatingTask = new Timeline(
                new KeyFrame(Duration.seconds(.05),
                (ActionEvent e)->{update();} 
            ));

        repeatingTask.setCycleCount(Timeline.INDEFINITE);

        if(inputDevice!=null)
        {
            repeatingTask.play();
        }

    }

    private void update()
    {
        if(inputDevice == null)
        {
            tryGetController();
            return;
        }

        try
        {
            inputDevice.update();
        }
        catch(IOException e)
        {
            // controller was disconnected.
            System.out.println("Disconnect!");
            l.setText("Controller Not Connected.");
            inputDevice = null;
            return;
        }

        System.out.println(inputDevice.getPosition());
    }

    private void tryGetController()
    {
        if(!InputDevice.getValidControllers().isEmpty())
        {
            inputDevice = new InputDevice(InputDevice.getValidControllers().get(0));
            l.setText("Controller: "+inputDevice.getController().getName());
        }
    }

}