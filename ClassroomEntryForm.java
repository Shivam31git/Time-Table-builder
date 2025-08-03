import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ClassroomEntryForm extends JFrame {

    private JTextField txtCapacity, txtNumComputers;
    private JCheckBox chkAV, chkLab;
    private JButton btnSubmit;

    public ClassroomEntryForm() {
        setTitle("Classroom Entry Form");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 2, 5, 5));

        // Creating components
        JLabel lblCapacity = new JLabel("Capacity:");
        txtCapacity = new JTextField();

        JLabel lblAV = new JLabel("AV Requirements:");
        chkAV = new JCheckBox();

        JLabel lblLab = new JLabel("Is Lab:");
        chkLab = new JCheckBox();

        JLabel lblComputers = new JLabel("Number of Computers:");
        txtNumComputers = new JTextField();

        btnSubmit = new JButton("Submit");

        // Adding components to frame
        add(lblCapacity);
        add(txtCapacity);
        add(lblAV);
        add(chkAV);
        add(lblLab);
        add(chkLab);
        add(lblComputers);
        add(txtNumComputers);
        add(new JLabel(""));  // Empty label for spacing
        add(btnSubmit);

        // Button click listener
        btnSubmit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Retrieve and validate data
                try {
                    int capacity = Integer.parseInt(txtCapacity.getText().trim());
                    boolean avRequired = chkAV.isSelected();
                    boolean isLab = chkLab.isSelected();
                    int numComputers = txtNumComputers.getText().trim().isEmpty() ? 0 : Integer.parseInt(txtNumComputers.getText().trim());

                    // Create classroom object (you can define your own Classroom class)
                    Classroom classroom = new Classroom(capacity, avRequired, isLab, numComputers);
                    // You may call a save method or add this classroom to a list/database
                    JOptionPane.showMessageDialog(null, "Classroom details saved successfully!");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Please enter valid numeric values for capacity and number of computers.");
                }
            }
        });
    }

    // Dummy Classroom class for demonstration purposes.
    class Classroom {
        int capacity;
        boolean avRequired;
        boolean lab;
        int numComputers;

        public Classroom(int capacity, boolean avRequired, boolean lab, int numComputers) {
            this.capacity = capacity;
            this.avRequired = avRequired;
            this.lab = lab;
            this.numComputers = numComputers;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ClassroomEntryForm().setVisible(true);
        });
    }
}
