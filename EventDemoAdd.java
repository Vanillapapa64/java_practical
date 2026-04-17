import java.awt.*;
import java.awt.event.*;

public class EventDemoAdd extends Frame {

    Label l1 = new Label("First Number");
    Label l2 = new Label("Second Number");
    TextField t1 = new TextField();
    TextField t2 = new TextField();
    Button b1 = new Button("Add");
    Label l3 = new Label("");
    BorderLayout c = new BorderLayout();
    EventDemoAdd() {
        Frame frm = new Frame("My Frame");
        frm.setLayout(c);
        l1.setBounds(30, 50, 100, 20);
        l2.setBounds(30, 100, 100, 20);
        t1.setBounds(150, 50, 100, 20);
        t2.setBounds(150, 100, 100, 20);
        b1.setBounds(100, 150, 80, 20);
        l3.setBounds(30,180,100,20);
        frm.add(l1);
        frm.add(l2);
        frm.add(t1);
        frm.add(t2);
        frm.add(b1);
        frm.add(l3);
        frm.setVisible (true);
        frm.setSize (500,500);
        // ActionListener l = new MyHandler();
        b1.addActionListener(new MyHandler());
       
        
    }          
    public class MyHandler implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            int a, b, s;
            a = Integer.parseInt(t1.getText());
            b = Integer.parseInt(t2.getText());
            s = a+b;
            l3.setText("The Sum is "+s);
        }      
    }
   
}
 class Demo
 {
  public static void main(String[] args) {
        EventDemoAdd obj = new EventDemoAdd();
    }
}