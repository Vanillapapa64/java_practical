package EventHandleDemo;
import java.applet.Applet;
import java.awt.*;
import java.awt.event.*;
/* <APPLET code = "MyApplet.class" width="300" height="200"></applet>  */
public class AppletEvntHnd extends Applet {

    Label l1 = new Label("First Number");
    Label l2 = new Label("Second Number");
    TextField t1 = new TextField();
    TextField t2 = new TextField();
    Button b1 = new Button("Add");
    Label l3 = new Label("");
    public void init() {
        //Frame frm = new Frame("My Frame");
        setLayout(null);
        l1.setBounds(30, 50, 100, 20);
        l2.setBounds(30, 100, 100, 20);
        t1.setBounds(150, 50, 100, 20);
        t2.setBounds(150, 100, 100, 20);
        b1.setBounds(100, 150, 80, 20);
        l3.setBounds(30,180,100,20);
        add(l1);
        add(l2);
        add(t1);
        add(t2);
        add(b1);
        add(l3);
       //setVisible (true);
       //setSize (500,500);
        b1.addActionListener(new MyHandler());
    }          
    public class MyHandler implements ActionListener {

        public void actionPerformed(ActionEvent e) {
            int a, b, s;
            a = Integer.parseInt(t1.getText());
            b = Integer.parseInt(t2.getText());
            s = a+b;
            l3.setText("The Sum is "+s);
        }      
    }
//    public static void main(String[] args) {
//        AppletEvntHnd obj = new AppletEvntHnd();
//    }
}

