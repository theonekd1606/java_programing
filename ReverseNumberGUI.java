import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ReverseNumberGUI extends JFrame implements ActionListener {

    JLabel label1, label2;
    JTextField inputField, resultField;
    JButton reverseButton;

    ReverseNumberGUI() {
        setTitle("Reverse Number");
        setSize(350, 200);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        label1 = new JLabel("Enter Number:");
        inputField = new JTextField(10);

        reverseButton = new JButton("Reverse");

        label2 = new JLabel("Reversed Number:");
        resultField = new JTextField(10);
        resultField.setEditable(false);

        reverseButton.addActionListener(this);

        add(label1);
        add(inputField);
        add(reverseButton);
        add(label2);
        add(resultField);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        int num = Integer.parseInt(inputField.getText());
        int reverse = 0;

        while (num != 0) {
            int digit = num % 10;
            reverse = reverse * 10 + digit;
            num = num / 10;
        }

        resultField.setText(String.valueOf(reverse));
    }

    public static void main(String[] args) {
        new ReverseNumberGUI();
    }
}