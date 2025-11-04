import java.awt.*;
import java.awt.event.*;

public class HarshaM_22MIY0043_2 extends Frame implements ActionListener {
    TextField nameField, ageField;
    Choice genderChoice, classChoice;
    CheckboxGroup mealGroup;
    Checkbox mealVeg, mealNonVeg, mealNo;
    List destinationList;
    Button submitButton, resetButton;
    TextArea outputArea;

    public HarshaM_22MIY0043_2() {
        
        setLayout(new FlowLayout());

        
        add(new Label("Name:"));
        nameField = new TextField(20);
        add(nameField);

        
        add(new Label("Age:"));
        ageField = new TextField(3);
        add(ageField);

      
        add(new Label("Gender:"));
        genderChoice = new Choice();
        genderChoice.add("Male");
        genderChoice.add("Female");
        genderChoice.add("Other");
        add(genderChoice);

        
        add(new Label("Class:"));
        classChoice = new Choice();
        classChoice.add("1 AC Class");
        classChoice.add("2 AC Class");
        classChoice.add("3 AC Class");
        classChoice.add("2 S");
        classChoice.add("CC");
        classChoice.add("Sleeper Class");
        classChoice.add("EC");
        classChoice.add("3 EC");
        add(classChoice);

        
        add(new Label("Meal Preference:"));
        mealGroup = new CheckboxGroup();
        mealVeg = new Checkbox("Veg", mealGroup, true);
        mealNonVeg = new Checkbox("Non-Veg", mealGroup, false);
        mealNo = new Checkbox("No Meal", mealGroup, false);
        add(mealVeg);
        add(mealNonVeg);
        add(mealNo);

        
        add(new Label("Destination:"));
        destinationList = new List(4, false);
        destinationList.add("Salem");
        destinationList.add("Bangalore");
        destinationList.add("Hyderabad");
        destinationList.add("Chennai");
        add(destinationList);

        
        submitButton = new Button("Submit");
        resetButton = new Button("Reset");
        add(submitButton);
        add(resetButton);

       
        outputArea = new TextArea(5, 40);
        add(outputArea);

       
        submitButton.addActionListener(this);
        resetButton.addActionListener(this);

       
        setTitle("Train Ticket Reservation by : Harsha M 22MIY0043");
        setSize(400, 400);
        setVisible(true);

       
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submitButton) {
            String name = nameField.getText();
            String age = ageField.getText();
            String gender = genderChoice.getSelectedItem();
            String travelClass = classChoice.getSelectedItem();
            String meal = mealGroup.getSelectedCheckbox().getLabel();
            String destination = destinationList.getSelectedItem();

            outputArea.setText("Reservation Details:\n");
            outputArea.append("Name: " + name + "\n");
            outputArea.append("Age: " + age + "\n");
            outputArea.append("Gender: " + gender + "\n");
            outputArea.append("Class: " + travelClass + "\n");
            outputArea.append("Meal: " + meal + "\n");
            outputArea.append("Destination: " + destination + "\n");
        } else if (ae.getSource() == resetButton) {
            nameField.setText("");
            ageField.setText("");
            genderChoice.select(0);
            classChoice.select(0);
            mealGroup.setSelectedCheckbox(mealNo);
            destinationList.select(0);
            outputArea.setText("");
        }
    }

    public static void main(String[] args) {
        new HarshaM_22MIY0043_2();
    }
}
