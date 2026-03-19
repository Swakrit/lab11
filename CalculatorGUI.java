import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorGUI implements ActionListener {

    JFrame f;
    JTextField tf;
    JButton b1,b2,b3,b4,b5,b6,b7,b8,b9,b0;
    JButton add,sub,mul,div,mod,eq,off;

    double num1,num2,result;
    String operator;

    CalculatorGUI(){

        f = new JFrame("Calculator");
        f.setLayout(new GridLayout(6,4,5,5));

        tf = new JTextField();
        f.add(tf);

        b1 = new JButton("1");
        b2 = new JButton("2");
        b3 = new JButton("3");
        add = new JButton("+");

        b4 = new JButton("4");
        b5 = new JButton("5");
        b6 = new JButton("6");
        sub = new JButton("-");

        b7 = new JButton("7");
        b8 = new JButton("8");
        b9 = new JButton("9");
        mul = new JButton("*");

        div = new JButton("/");
        b0 = new JButton("0");
        mod = new JButton("%");
        eq = new JButton("=");

        off = new JButton("OFF");

        JButton buttons[] = {b1,b2,b3,add,b4,b5,b6,sub,b7,b8,b9,mul,div,b0,mod,eq};

        for(JButton b : buttons){
            f.add(b);
            b.addActionListener(this);
        }

        f.add(off);
        off.addActionListener(this);

        f.setSize(300,300);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        String s = e.getActionCommand();

        if(s.charAt(0)>='0' && s.charAt(0)<='9'){
            tf.setText(tf.getText()+s);
        }

        else if(s.equals("+")||s.equals("-")||s.equals("*")||s.equals("/")||s.equals("%")){
            num1 = Double.parseDouble(tf.getText());
            operator = s;
            tf.setText("");
        }

        else if(s.equals("=")){
            num2 = Double.parseDouble(tf.getText());

            if(operator.equals("+"))
                result = num1 + num2;
            if(operator.equals("-"))
                result = num1 - num2;
            if(operator.equals("*"))
                result = num1 * num2;
            if(operator.equals("/"))
                result = num1 / num2;
            if(operator.equals("%"))
                result = num1 % num2;

            tf.setText(""+result);
        }

        else if(s.equals("OFF")){
            System.exit(0);
        }
    }

    public static void main(String[] args){
        new CalculatorGUI();
    }
}