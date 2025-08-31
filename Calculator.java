import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener,KeyListener{
    private JTextField display;
    private JLabel historyLabel;
    private String operator;
    private double firstnumber,secondnumber,result;

    public Calculator(){
        setTitle("Calculator");
        setSize(400,550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new GridLayout(2,1));

        historyLabel=new JLabel("",SwingConstants.RIGHT);
        historyLabel.setFont(new Font("Arial",Font.PLAIN,18));
        historyLabel.setForeground(Color.GRAY);
        topPanel.add(historyLabel);

        display=new JTextField();
        display.setEditable(true);
        display.setFont(new Font("Arial",Font.BOLD,28));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.addKeyListener(this);
        topPanel.add(display);
        add(topPanel, BorderLayout.NORTH);

        JPanel panel=new JPanel();
        panel.setLayout(new GridLayout(5,4,10,10));

        String[] buttons={
            "7","8","9","/",
            "4","5","6","*",
            "1","2","3","-",
            "0","C","=","+",
            ".","<-"
        };

        for(String text:buttons){
            JButton button=new JButton(text);
            button.setFont(new Font("Arial",Font.BOLD,20));
            button.addActionListener(this);
            panel.add(button);
        }

        add(panel,BorderLayout.CENTER);
        this.addKeyListener(this);
        setFocusable(true);
    }
    @Override
    public void actionPerformed(ActionEvent e){
        String command=e.getActionCommand();
        handleInput(command);
    }
    private void handleInput(String command){
        if(command.charAt(0)>='0'&& command.charAt(0)<='9'){
            display.setText(display.getText()+command);
        }else if(command.equals(".")){
            if(!display.getText().contains(".")){
                display.setText(display.getText()+".");
            }
        }else if(command.equals("C")){
            display.setText("");
            firstnumber=secondnumber=result=0;
            operator=null;
        }else if(command.equals("<-")){
            String current=display.getText();
            if(current.length()>0){
                display.setText(current.substring(0,current.length()-1));
            }
        }else if (command.equals("=")){
            try{
            secondnumber=Double.parseDouble(display.getText());
            historyLabel.setText(firstnumber+" "+operator+" "+secondnumber+"=");
            switch(operator){
                case "+":result=firstnumber+secondnumber;break;
                case "-":result=firstnumber-secondnumber;break;
                case "*":result=firstnumber*secondnumber;break;
                case "/":
                if (secondnumber==0){
                    display.setText("Error");
                    return;
                }
                result=firstnumber/secondnumber;break;
            }
            display.setText(""+result);
            operator=null;
        }catch(Exception e){
            display.setText("Error");
        }
    }else{
        if(!display.getText().isEmpty()){
            operator=command;
            firstnumber=Double.parseDouble(display.getText());
            historyLabel.setText(display.getText()+" "+operator);
            display.setText("");
        }
    }
}
    @Override
    public void keyTyped(KeyEvent e){
        char c=e.getKeyChar();
        if((c>='0' && c<='9') || c=='.' || c=='+' || c=='-' || c=='*' || c=='/'){
            handleInput(String.valueOf(c));
        }else if(c=='\n'){
            handleInput("=");
        }else if(c=='c' || c=='C'){
            handleInput("C");
        }

    }
    @Override public void keyPressed(KeyEvent e){int code = e.getKeyCode();
    
     if (code == KeyEvent.VK_BACK_SPACE) { 
        handleInput("<-");
    } 
    else if (code == KeyEvent.VK_ESCAPE) { 
        handleInput("C");
    }}
    @Override public void keyReleased(KeyEvent e){}

    public static void main(String[] args){
        SwingUtilities.invokeLater(()->{
            Calculator calc=new Calculator();
            calc.setVisible(true);
        });
    }
}