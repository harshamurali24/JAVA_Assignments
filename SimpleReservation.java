import java.awt.*;
import java.awt.event.*;

public class HarshaM_22MIY0043_2 {
    public static void main(String[] args) {
        // Create a new Frame (window)
        Frame frame = new Frame("Train Ticket Reservation by : Harsha M 22MIY0043");

        // Set the layout for the frame
        frame.setLayout(new GridLayout(7, 2, 10, 10));

        // Create components for the form
        Label nameLabel = new Label("Name:");
        TextField nameField = new TextField();

        Label ageLabel = new Label("Age:");
        TextField ageField = new TextField();

        Label genderLabel = new Label("Gender:");
        Choice genderChoice = new Choice();
        genderChoice.add("Male");
        genderChoice.add("Female");
        genderChoice.add("Other");

        Label destinationLabel = new Label("Destination:");
        Choice destinationChoice = new Choice();
        destinationChoice.add("Salem");
        destinationChoice.add("Bangalore");
        destinationChoice.add("Hyderabad");
        destinationChoice.add("Chennai");

        Label classLabel = new Label("Class:");
        Choice classChoice = new Choice();
        classChoice.add("First Class");
        classChoice.add("Second Class");
        classChoice.add("Sleeper Class");

        Label mealLabel = new Label("Meal Preference:");
        CheckboxGroup mealGroup = new CheckboxGroup();
        Checkbox mealYes = new Checkbox("Yes", mealGroup, false);
        Checkbox mealNo = new Checkbox("No", mealGroup, true);

        Button submitButton = new Button("Submit");

        // Add action listener to the submit button
        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                String age = ageField.getText();
                String gender = genderChoice.getSelectedItem();
                String destination = destinationChoice.getSelectedItem();
                String ticketClass = classChoice.getSelectedItem();
                String meal = mealGroup.getSelectedCheckbox().getLabel();

                // Display the booking details in a dialog
                Dialog dialog = new Dialog(frame, "Booking Confirmation", true);
                dialog.setLayout(new FlowLayout());
                dialog.setSize(300, 200);

                Label messageLabel = new Label(
                        "Booking Details:\n" +
                        "Name: " + name + "\n" +
                        "Age: " + age + "\n" +
                        "Gender: " + gender + "\n" +
                        "Destination: " + destination + "\n" +
                        "Class: " + ticketClass + "\n" +
                        "Meal: " + meal
                );
                dialog.add(messageLabel);

                Button okButton = new Button("OK");
                okButton.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e1) {
                        dialog.setVisible(false);
                    }
                });
                dialog.add(okButton);

                dialog.setVisible(true);
            }
        });

        // Add components to the frame
        frame.add(nameLabel);
        frame.add(nameField);
        frame.add(ageLabel);
        frame.add(ageField);
        frame.add(genderLabel);
        frame.add(genderChoice);
        frame.add(destinationLabel);
        frame.add(destinationChoice);
        frame.add(classLabel);
        frame.add(classChoice);
        frame.add(mealLabel);
        frame.add(mealYes);
        frame.add(new Label("")); // Empty space for alignment
        frame.add(mealNo);
        frame.add(new Label("")); // Empty space for alignment
        frame.add(submitButton);

        // Set frame properties
        frame.setSize(400, 400);
        frame.setVisible(true);

        // Close the application on window close
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
    }
}
