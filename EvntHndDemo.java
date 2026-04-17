package EventHandleDemo;
import java.applet.Applet;
import java.awt.*;
import java.awt.event.*;
public class EvntHndDemo extends Applet
{   Label l1 = new Label("First Number");
    Label l2 = new Label("Second Number");
    TextField t1 = new TextField();
    TextField t2 = new TextField();
    Button b1 = new Button("Add"); 
    Checkbox x = new Checkbox();
   public void init() {
              //Frame frm = new Frame("My Frame");
              setLayout(new FlowLayout());
              // l1.setBounds(30,50,100,20);
               //l2.setBounds(30,100,100,20);
               //t1.setBounds(150,50,100,20);
               //t2.setBounds(150,100,100,20);
               //b1.setBounds(100,150,80,20);
              
              add(l2);
              add(t1);
              
              add(b1);
              add(l1);
              add(t2);
//              setVisible(true);
//              setSize(500,500);
   }
//    public static void main(String[] args) {
//        EvntHndDemo obj = new EvntHndDemo();
//    }
}
