package test;

import net.java.games.input.*;


/**
 * whatever?
 */
public class App 
{


    void test()
    {
        
        Controller controller = getController();
        if(controller == null)
        {
            System.out.println("Controller not connected.");
            return;
        }

         System.out.println("Controller: "+controller.getName());
        
        for(Component comp : controller.getComponents())
        {
        	System.out.println(comp.getName());
        }
        
        
        while(true)
        {
        	if(!controller.poll()){ return; }
        	
        	EventQueue queue = controller.getEventQueue();

			// Create an event object for the underlying plugin to populate 
			Event event = new Event();

			// For each object in the queue 
			while (queue.getNextEvent(event)) 
            {
                //if(event.getComponent().isAnalog()) {continue;}

                System.out.println(event.getComponent().getName());//+": has been " + (event.getValue()==0f?"released.":"pressed." ));
			}
            System.out.println("Loop iter. Y axis value:"+controller.getComponents()[0].getPollData());


            try 
            {
				Thread.sleep(500);
			} 
            catch (InterruptedException e)
            {
				e.printStackTrace();
			}
      
        }
    }

    public static void main(String[] args)
    {
       
       App app = new App();
       app.test();
        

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
