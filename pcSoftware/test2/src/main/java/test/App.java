package test;

import net.java.games.input.*;


/**
 * whatever?
 */
public class App 
{

    public App() 
    {
			/* Get the available controllers */
		Controller[] controllers = ControllerEnvironment
				.getDefaultEnvironment().getControllers();

		/*
		 * Loop through the controllers, check the type of each one, and save
		 * the first mouse we find.
		 */
		Controller firstMouse = null;
		for (int i = 0; i < controllers.length && firstMouse == null; i++) {
			if (controllers[i].getType() == Controller.Type.MOUSE) {
				// Found a mouse
				firstMouse = controllers[i];
			}
		}
		if (firstMouse == null) {
			// Couldn't find a mouse
			System.out.println("Found no mouse");
			System.exit(0);
		}

		System.out.println("First mouse is: " + firstMouse.getName());

		while (true) {
			/* Poll the controller */
			firstMouse.poll();

			/* Get all the axis and buttons */
			Component[] components = firstMouse.getComponents();
			StringBuffer buffer = new StringBuffer();

			/* For each component, get it's name, and it's current value */
			for (int i = 0; i < components.length; i++) {
				if (i > 0) {
					buffer.append(", ");
				}
				buffer.append(components[i].getName());
				buffer.append(": ");
				if (components[i].isAnalog()) {
					/* Get the value at the last poll of this component */
					buffer.append(components[i].getPollData());
				} else {
					if (components[i].getPollData() == 1.0f) {
						buffer.append("On");
					} else {
						buffer.append("Off");
					}
				}
			}
			System.out.println(buffer.toString());

			/*
			 * Sleep for 20 millis, this is just so the example doesn't thrash
			 * the system.
			 */
			try {
				Thread.sleep(20);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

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
       //app.test();
        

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
