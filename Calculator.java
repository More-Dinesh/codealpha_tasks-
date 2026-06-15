import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener {

    JTextField tf;
    JButton b1,b2,b3,b4,b5,b6,b7,b8,b9,b0,bAdd,bSub,bMul,bDiv,bEq,bClr;

    double num1, num2, result;
    String operator;

    Calculator() {

        setTitle("Calculator App");

        tf = new JTextField();
        tf.setBounds(30, 20, 220, 40);
        add(tf);

        b1 = new JButton("1");
        b2 = new JButton("2");
        b3 = new JButton("3");
        b4 = new JButton("4");
        b5 = new JButton("5");
        b6 = new JButton("6");
        b7 = new JButton("7");
        b8 = new JButton("8");
        b9 = new JButton("9");
        b0 = new JButton("0");

        bAdd = new JButton("+");
        bSub = new JButton("-");
        bMul = new JButton("*");
        bDiv = new JButton("/");
        bEq = new JButton("=");
        bClr = new JButton("C");

        JButton[] buttons = {
            b1,b2,b3,b4,b5,b6,b7,b8,b9,b0,
            bAdd,bSub,bMul,bDiv,bEq,bClr
        };

        int x = 30, y = 80;

        for (int i = 0; i < buttons.length; i++) {

            buttons[i].setBounds(x, y, 50, 40);
            add(buttons[i]);
            buttons[i].addActionListener(this);

            x += 60;

            if ((i+1)%4 == 0) {
                x = 30;
                y += 50;
            }
        }

        setSize(300,350);
        setLayout(null);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {

        String s = e.getActionCommand();

        if (s.charAt(0) >= '0' && s.charAt(0) <= '9') {
            tf.setText(tf.getText() + s);
        }

        else if (s.equals("C")) {
            tf.setText("");
        }

        else if (s.equals("=")) {

            num2 = Double.parseDouble(tf.getText());

            switch(operator) {

                case "+":
                    result = num1 + num2;
                    break;

                case "-":
                    result = num1 - num2;
                    break;

                case "*":
                    result = num1 * num2;
                    break;

                case "/":
                    result = num1 / num2;
                    break;
            }

            tf.setText("" + result);
        }

        else {

            num1 = Double.parseDouble(tf.getText());
            operator = s;
            tf.setText("");
        }
    }

    public static void main(String[] args) {
        new Calculator();
    }
}