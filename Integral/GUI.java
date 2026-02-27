import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * A GUI application for calculating integrals using different methods.
 */
public class GUI {

    /**
     * Starts the Integral Calculator application.
     */
    public static void startApplication() {
        // Create the main application frame
        JFrame frame = new JFrame("Integral Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200); // Frame size increased for better layout
        frame.setLayout(null);
        frame.setResizable(false); // Disable window resizing

        // Define coordinate offsets for layout
        int xOffset = 50;
        int yOffset = 10; // Moved everything 100 pixels up

        // Create labels and input fields for the bounds
        JLabel upperBoundLabel = new JLabel("b"); // Upper bound label
        upperBoundLabel.setBounds(xOffset, yOffset, 20, 20);

        JTextField upperBoundField = new JTextField(); // Upper bound input
        upperBoundField.setBounds(xOffset + 20, yOffset, 50, 20);

        JLabel lowerBoundLabel = new JLabel("a"); // Lower bound label
        lowerBoundLabel.setBounds(xOffset, yOffset + 30, 20, 20);

        JTextField lowerBoundField = new JTextField(); // Lower bound input
        lowerBoundField.setBounds(xOffset + 20, yOffset + 30, 50, 20);

        // Create the integral symbol
        JLabel integralSymbol = new JLabel("∫");
        integralSymbol.setFont(new Font("Serif", Font.BOLD, 40));
        integralSymbol.setBounds(130, yOffset, 40, 50);

        // Create the function input field
        JTextField functionField = new JTextField();
        functionField.setBounds(150, yOffset + 12, 200, 20);

        // Create the calculate button
        JButton calculateButton = new JButton("Calculate");
        calculateButton.setBounds(150, yOffset + 50, 100, 30);

        // Create result labels for displaying output
        JLabel midpointResultLabel = new JLabel("Result using midpoint method: ");
        JLabel trapezoidalResultLabel = new JLabel("Result using trapezoidal method: ");
        JLabel analysisResultLabel = new JLabel("Result using analysis method: ");

        midpointResultLabel.setBounds(0, 100, 300, 20);
        trapezoidalResultLabel.setBounds(0, 120, 300, 20);
        analysisResultLabel.setBounds(0, 140, 300, 20);

        // Add action listener for the calculate button
        calculateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    // Read user inputs
                    String function = functionField.getText();
                    double lowerBound = Double.parseDouble(lowerBoundField.getText());
                    double upperBound = Double.parseDouble(upperBoundField.getText());

                    // Calculate and display results using different methods
                    midpointResultLabel.setText("Result using midpoint method: " +
                            Integral.calculate_with_midpoint(lowerBound, upperBound, function));

                    trapezoidalResultLabel.setText("Result using trapezoidal method: " +
                            Integral.calculate_with_trapezoidals(lowerBound, upperBound, function));

                    analysisResultLabel.setText("Result using analysis method: " +
                            Integral.calculate_with_trapezoidals(lowerBound, upperBound, function));
                } catch (NumberFormatException ex) {
                    // Handle invalid input
                    JOptionPane.showMessageDialog(frame, "Invalid input! Please enter valid numbers.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Add all components to the frame
        frame.add(upperBoundLabel);
        frame.add(upperBoundField);
        frame.add(lowerBoundLabel);
        frame.add(lowerBoundField);
        frame.add(integralSymbol);
        frame.add(functionField);
        frame.add(calculateButton);
        frame.add(midpointResultLabel);
        frame.add(trapezoidalResultLabel);
        frame.add(analysisResultLabel);

        // Make the frame visible
        frame.setVisible(true);
    }
}