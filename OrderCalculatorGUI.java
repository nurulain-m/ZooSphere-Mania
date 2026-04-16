import java.awt.*;
import java.awt.event.*;
import java.text.DecimalFormat;
import javax.swing.*;

/**
   The OrderCalculatorGUI class creates the GUI for the
   ZOOSPHERE MANIA application.
*/
public class OrderCalculatorGUI extends JFrame {
   private ZonePanel zones;          // ZONE panel
   private QuantityPanel quantity;   // QUANTITY panel
   private SpecialAdditon spadd;     // SPA panel
   private GreetingPanelZoo banner;  // To display a greeting
   private JPanel buttonPanel;       // To hold the buttons
   private JButton calcButton;       // To calculate the cost
   private Order order;

   private final double TAX_RATE = 0.06; // Sales tax rate
   private JButton registerButton;
   private boolean hasCalculated = false;

   private JPanel mainPanel;


   /** Constructor */
   public OrderCalculatorGUI() {
      // Display a title.
      setTitle("ZOOSPHERE MANIA");

      // Specify an action for the close button.
      setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

      // Create a layout manager.
      setLayout(new GridBagLayout());

      // Create the custom panels.
      banner = new GreetingPanelZoo();
      zones = new ZonePanel();
      quantity = new QuantityPanel();
      spadd = new SpecialAdditon();

      // Create the button panel.
      buildButtonPanel();

      // Add the components to the content pane.
      mainPanel = new backgroundpnl("images/background.jpg"); // Use your actual image path
      ((backgroundpnl) mainPanel).setOpacity(0.2f);
      
      zones = new ZonePanel();
      quantity = new QuantityPanel();
      spadd = new SpecialAdditon();

      // Make them transparent
      zones.setOpaque(false);
      zones.setBackground(new Color(0, 0, 0, 0));

      quantity.setOpaque(false);
      quantity.setBackground(new Color(0, 0, 0, 0));

      spadd.setOpaque(false);
      spadd.setBackground(new Color(0, 0, 0, 0));


      mainPanel.setLayout(new BorderLayout());

      mainPanel.add(banner, BorderLayout.NORTH);
      mainPanel.add(zones, BorderLayout.WEST);
      mainPanel.add(quantity, BorderLayout.CENTER);
      mainPanel.add(spadd, BorderLayout.EAST);
      mainPanel.add(buttonPanel, BorderLayout.SOUTH);

      // Place mainPanel in the center of JFrame
      add(mainPanel, new GridBagConstraints());

      setResizable(true);
      mainPanel.setPreferredSize(mainPanel.getPreferredSize());

      // Pack the contents of the window and display it.
      pack();
      setVisible(true);
   }

   /** Build the button panel */
   private void buildButtonPanel() {
      buttonPanel = new JPanel();

      calcButton = new JButton("Calculate");
      registerButton = new JButton("Next");

      // Register the action listeners.
      calcButton.addActionListener(new CalcButtonListener());
      registerButton.addActionListener(new RegisterButtonListener());

      // Add the buttons to the button panel.
      buttonPanel.add(calcButton);
      buttonPanel.add(registerButton);
   }

   private class CalcButtonListener implements ActionListener {
   public void actionPerformed(ActionEvent e) {
      // 🔎 Debug prints at the very start
      System.out.println("Zone index: " + zones.getSelectedZoneIndex());
      System.out.println("Adult qty: " + quantity.getAdultQty());
      System.out.println("Senior qty: " + quantity.getSeniorQty());
      System.out.println("Kids qty: " + quantity.getKidsQty());
      System.out.println("Foreigner qty: " + quantity.getForeignerQty());
      System.out.println("Addition index: " + spadd.getSelectedAdditionIndex());

   // Then continue with your calculation
      int zone = zones.getSelectedZoneIndex();
      int adult = quantity.getAdultQty();
      int senior = quantity.getSeniorQty();
      int kids = quantity.getKidsQty();
      int foreigner = quantity.getForeignerQty();
      int addition = spadd.getSelectedAdditionIndex();

         double subtotal = 0.0;

         if (adult + senior + kids + foreigner <= 0) {
         JOptionPane.showMessageDialog(OrderCalculatorGUI.this,
            "Please enter at least one quantity before calculating.",
            "Quantity Missing", JOptionPane.WARNING_MESSAGE);
         return;
         }

         //Ticket price calculation
         double adultPrice = 10;
         double seniorPrice = 5;
         double kidsPrice = 2;
         double foreignerPrice = 20;

         //zone price
         double zoneCharge = 0.0;

         if (zone == 0) { // Individual zones
            zoneCharge = 15;
         } else if (zone == 1) { 
            zoneCharge = 25;
         } else if (zone == 2) { 
            zoneCharge = 30;
         }

         // Special addition price
         double additionCharge = 0.0;

         if (addition == 0) { // Sight seeing
            additionCharge = 0;
         } else if (addition == 1) { // Feeding
            additionCharge = 5;
         } else if (addition == 2) { // Animal care
            additionCharge = 10;
         }

         subtotal = (adult*adultPrice) + (senior*seniorPrice) + (kids*kidsPrice) + (foreigner*foreignerPrice)
                     + zoneCharge + additionCharge;

         double tax = subtotal * TAX_RATE;
         double total = subtotal + tax;

         DecimalFormat rm = new DecimalFormat("0.00");
         JOptionPane.showMessageDialog(null,
            "Subtotal: RM " + rm.format(subtotal) + "\n" +
            "Tax (6%) : RM " + rm.format(tax) + "\n" +
            "Total: RM " + rm.format(total),
            "Total Calculation", JOptionPane.INFORMATION_MESSAGE);

         String zoneName = zones.getZoneName();
         String addOn = spadd.getAdditionName();
         order = new Order("",zoneName, adult, senior, kids, foreigner, addOn, total);

         hasCalculated = true;
      }
   }

   /** Handles Next button */
   private class RegisterButtonListener implements ActionListener {
      public void actionPerformed(ActionEvent e) {
         int adult = quantity.getAdultQty();
         int senior = quantity.getSeniorQty();
         int kids = quantity.getKidsQty();
         int foreigner = quantity.getForeignerQty(); 

         if (adult + senior + kids + foreigner <= 0) {
            JOptionPane.showMessageDialog(OrderCalculatorGUI.this,
               "Please make a selection before registering.",
               "Warning", JOptionPane.WARNING_MESSAGE);
            return;
         }

         if (!hasCalculated) {
            JOptionPane.showMessageDialog(OrderCalculatorGUI.this,
               "Please press Calculate first before registering.",
               "Warning", JOptionPane.WARNING_MESSAGE);
            return;
         }

         Register register = new Register(order);
         register.createAndShowGUI();
         setVisible(false);
      }
   }
}