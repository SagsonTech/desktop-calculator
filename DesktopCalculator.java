import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class DesktopCalculator implements ActionListener {
    private JFrame mainframe;
    private JTextField display;
    private JPanel buttonPanel;
    private JButton addBtn, subBtn, mulBtn, divBtn, eqBtn, clrBtn;
    private JButton[] operationBtns = new JButton[6];
    private JButton[] numberBtns = new JButton[10];

    private double num1, num2;
    private char operation;

    public DesktopCalculator() {
        mainframe = new JFrame("Calculator");
        mainframe.setSize(300, 400);
        mainframe.setLayout(new BorderLayout());
        mainframe.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        display = new JTextField();
        display.setEditable(false);
        display.setBackground(Color.BLACK);
        display.setForeground(Color.WHITE);
        display.setFont(new Font("Arial", Font.BOLD, 24));
        mainframe.add(display, BorderLayout.NORTH);

        addBtn = new JButton("+");
        subBtn = new JButton("-");
        mulBtn = new JButton("*");
        divBtn = new JButton("/");
        eqBtn = new JButton("=");
        clrBtn = new JButton("C");

        operationBtns[0] = addBtn;
        operationBtns[1] = subBtn;
        operationBtns[2] = mulBtn;
        operationBtns[3] = divBtn;
        operationBtns[4] = eqBtn;
        operationBtns[5] = clrBtn;

        for (JButton operationBtn : operationBtns) {
            operationBtn.addActionListener(this);
            operationBtn.setFont(new Font("Arial", Font.BOLD, 18));
        }

        for (int i = 0; i < 10; i++) {
            numberBtns[i] = new JButton(String.valueOf(i));
            numberBtns[i].addActionListener(this);
            numberBtns[i].setFont(new Font("Arial", Font.BOLD, 18));
        }

        buttonPanel = new JPanel(new GridLayout(4, 4, 10, 10));
        buttonPanel.add(numberBtns[1]);
        buttonPanel.add(numberBtns[2]);
        buttonPanel.add(numberBtns[3]);
        buttonPanel.add(addBtn);
        buttonPanel.add(numberBtns[4]);
        buttonPanel.add(numberBtns[5]);
        buttonPanel.add(numberBtns[6]);
        buttonPanel.add(subBtn);
        buttonPanel.add(numberBtns[7]);
        buttonPanel.add(numberBtns[8]);
        buttonPanel.add(numberBtns[9]);
        buttonPanel.add(mulBtn);
        buttonPanel.add(clrBtn);
        buttonPanel.add(numberBtns[0]);
        buttonPanel.add(eqBtn);
        buttonPanel.add(divBtn);

        mainframe.add(buttonPanel, BorderLayout.CENTER);

        mainframe.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        for (int i = 0; i < numberBtns.length; i++) {
            if (e.getSource() == numberBtns[i]) {
                display.setText(display.getText().concat(String.valueOf(i)));
            }
        }

        if (e.getSource() == clrBtn)
            display.setText("");

        if (e.getSource() == addBtn || e.getSource() == subBtn || e.getSource() == mulBtn || e.getSource() == divBtn) {
            num1 = Double.parseDouble(display.getText());
            operation = e.getActionCommand().charAt(0);
            display.setText("");
        }

        if (e.getSource() == eqBtn) {
            num2 = Double.parseDouble(display.getText());
            double result = 0;

            switch (operation) {
                case '+':
                    result = num1 + num2;
                    break;

                case '-':
                    result = num1 - num2;
                    break;

                case '*':
                    result = num1 * num2;
                    break;

                case '/':
                    result = num1 / num2;
                    break;
                default:
                    break;
            }

            display.setText(String.valueOf(result));
        }
    }

    public static void main(String[] args) {
        new DesktopCalculator();
    }
}