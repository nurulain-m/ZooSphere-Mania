import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Register {

    JFrame frame = new JFrame("Registration Form");
    private Order order;

    public Register(Order order){
        this.order = order;
    }

    private JPanel row(String title, JComponent value) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        p.setAlignmentX(Component.LEFT_ALIGNMENT); 
        p.add(new JLabel(title));
        p.add(value);
        return p;
    }

    public void createAndShowGUI(){

       //create border
        JPanel pnlRegister = new JPanel(new GridLayout(5, 2, 10, 10));
        pnlRegister.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        pnlRegister.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        
        //JLabel 
        pnlRegister.add(new JLabel("Email *"));
        JTextField etrEmail = new JTextField();
        pnlRegister.add(etrEmail);


        pnlRegister.add(new JLabel("Password *"));
        JPasswordField etrPassword = new JPasswordField();
        pnlRegister.add(etrPassword);

        pnlRegister.add(new JLabel("Name *"));
        JTextField etrName = new JTextField();
        pnlRegister.add(etrName);

        pnlRegister.add(new JLabel("Contact Number *"));
        JFormattedTextField etrContact = new JFormattedTextField();
        pnlRegister.add(etrContact);

        // Submit button 
        JButton btnBack = new JButton("Back");
        pnlRegister.add(btnBack);

        btnBack.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
        frame.dispose();              // tutup Register
        new OrderCalculatorGUI();     // buka balik main GUI
            }
        });

        JButton btnSubmit = new JButton("Register"); 
        pnlRegister.add(btnSubmit);
        btnSubmit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                String email = etrEmail.getText();
                String password = new String(etrPassword.getPassword());
                String name = etrName.getText();
                String contact = etrContact.getText();


                String nameFormatted = name.isEmpty() ? "" : name.substring(0,1).toUpperCase() + name.substring(1);

                JPanel panel = new JPanel();
                panel.setLayout (new BoxLayout(panel, BoxLayout.Y_AXIS));

                JLabel lblName = new JLabel(nameFormatted);
                lblName.setForeground(Color.BLUE);
                panel.add(row("Name: ", lblName));

                JLabel lblZone = new JLabel( order.getZone());
                lblZone.setForeground(Color.BLUE);
                panel.add(row("Zone: ", lblZone));

                JLabel lblCategory = new JLabel(" Category:");
                lblCategory.setAlignmentX(Component.LEFT_ALIGNMENT);
                panel.add(lblCategory);

                JPanel category = new JPanel();
                category.setLayout(new BoxLayout(category, BoxLayout.Y_AXIS));
                category.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));
                category.setAlignmentX(Component.LEFT_ALIGNMENT);

                if(email.isEmpty() || password.isEmpty() || name.isEmpty() || contact.isEmpty()){
            JOptionPane.showMessageDialog(frame, "Please fill in all required fields.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if(password.length() < 8){
            JOptionPane.showMessageDialog(frame, "Password must be at least 8 characters long.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if(!email.contains("@") ){
            JOptionPane.showMessageDialog(frame, "Please enter a valid email address.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 🚨 Contact number validation
        if(!contact.matches("\\d+")) {
            JOptionPane.showMessageDialog(frame, "Contact number must contain only digits.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if(contact.length() < 10) {
            JOptionPane.showMessageDialog(frame, "Please enter valid number phone.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }


                if (order.getAdultQty() > 0){
                    JLabel adult = new JLabel("Adult x " + order.getAdultQty());
                    adult.setForeground(Color.BLUE);
                    category.add(adult);
                }
                if (order.getSeniorQty() > 0){
                    JLabel senior = new JLabel("Senior Citizen x " + order.getSeniorQty());
                    senior.setForeground(Color.BLUE);
                    category.add(senior);
                }
                if(order.getKidsQty() > 0){
                    JLabel kids = new JLabel("Kids x " + order.getKidsQty());
                    kids.setForeground(Color.BLUE);
                    category.add(kids);
                }
                if(order.getforeignerQty() > 0){
                    JLabel others = new JLabel("Foreigner  x " + order.getforeignerQty());
                    others.setForeground(Color.BLUE);
                    category.add(others);
                }
                panel.add(category);

        
                JLabel lblAddOn = new JLabel(order.getAddition());
                lblAddOn.setForeground(Color.BLUE);
                panel.add(row("Add On: ", lblAddOn));

                JLabel lblTotalPrice = new JLabel(" RM " + String.format("%.2f", order.getTotalPrice()));
                lblTotalPrice.setForeground(Color.BLUE);
                panel.add(row("Total Price: ", lblTotalPrice));
            
                JOptionPane.showMessageDialog(frame, panel, "Receipt", JOptionPane.INFORMATION_MESSAGE);

               String [] choose = {"Menu", "Exit"};
               int choice = JOptionPane.showOptionDialog(frame, "Registration Successful!", "Success",
               JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, choose, choose[0]);
                if (choice == 0){
                 frame.dispose();              // exit program 
                 new OrderCalculatorGUI();     // back to main GUI
                }
                else{
                 System.exit(0);
                }
            }
        });
  
        //set frame
        frame.setLayout(new GridBagLayout());
        frame.add(pnlRegister);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pnlRegister.setPreferredSize(new Dimension(300, 200));
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        
    }
}