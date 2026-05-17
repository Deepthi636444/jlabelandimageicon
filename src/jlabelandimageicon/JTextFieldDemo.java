package jlabelandimageicon;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class JTextFieldDemo {
  public JTextFieldDemo() {

   //set up the JFrame
	  JFrame jfrm = new JFrame("JTextFieldDemo");
	  jfrm.setLayout(new FlowLayout());
	  jfrm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	  jfrm.setSize(300,150);
	  
	  JTextField jtf = new JTextField(15);
	  jfrm.add(jtf);

	  	//Add a Label to display text
	  JLabel jlab = new JLabel("Enter text and press ENTER");
	  jfrm.add(jlab);

	  //Handle action events
	  jtf.addActionListener(new ActionListener() {
		  public void actionPerformed(ActionEvent ae) {
			  //show text when user presses ENTER
			  jlab.setText(jtf.getText());
		  }
});

	  //display the frame
	  jfrm.setVisible(true);
  }

public static void main(String[] args) {
	//create the frame on the event dispatching thread
	SwingUtilities.invokeLater(new Runnable() {
		public void run() {
			new JTextFieldDemo();
		}
	});
}
}

