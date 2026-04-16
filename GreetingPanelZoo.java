import javax.swing.*;

/*
   The GreetingPanel class displays a greeting in a panel.
*/

public class GreetingPanelZoo extends JPanel
{
   private JLabel greeting; // To display a greeting

   /**
      Constructor
   */

   public GreetingPanelZoo()
   {
      // Create the label.
      greeting = new JLabel("Welcome To ZOOSPHERE MANIA");

      // Add the label to this panel.
      add(greeting);
   }
}
