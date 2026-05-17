package jlabelandimageicon;

import java.awt.*;
import javax.swing.*;

public class JLabelDemo {
  public JLabelDemo() {

//set up the JFrame
JFrame jfrm = new JFrame("JLabelDemo of hourglass");
jfrm.setLayout(new FlowLayout());// arranges components in left to right flow
jfrm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//tells the  application to terminate when the window is closed
jfrm.setSize(550,600);
//create an icon
ImageIcon ii = new ImageIcon("hourglass.jpeg");

//create a label
JLabel jl=new JLabel("Hourglass",ii,JLabel.CENTER);

//Add the label to the content pane
jfrm.add(jl);

//display the frame
jfrm.setVisible(true);
}
  public static void main(String[] args) {
	//Create the frame on the event dispatching thread.
	SwingUtilities.invokeLater(new Runnable() {
	public void run() {
	new JLabelDemo();
	}
	});
}
}


