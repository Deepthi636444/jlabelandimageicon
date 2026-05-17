package jlabelandimageicon;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class JButtonDemo implements ActionListener {
	JLabel jlab;
	public JButtonDemo() {
		// set up the  Frame
        JFrame jfrm = new JFrame("JButton Demo");
        jfrm.setLayout(new FlowLayout());
        jfrm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jfrm.setSize(300, 200);
        // Load Image Icon
        ImageIcon hourglass = new ImageIcon("hourglass.jpeg");

        // Create Button with Icon
        JButton jb = new JButton(hourglass);
        jb.setActionCommand("Hourglass");

        // Add Action Listener
        jb.addActionListener(this);
        jfrm.add(jb);

                // Load Icons
                ImageIcon analog = new ImageIcon("analog.jpeg");
                jb=new JButton(analog);
                jb.setActionCommand("Analog Clock");
                jb.addActionListener(this);
                jfrm.add(jb);
                
                ImageIcon digital = new ImageIcon("digital.jpeg");
                jb = new JButton(digital);
                jb.setActionCommand("Digital Clock");
                jb.addActionListener(this);
                jfrm.add(jb);
                
                ImageIcon stopwatch = new ImageIcon("stopwatch.jpeg");
                jb = new JButton(stopwatch);
                jb.setActionCommand("Stopwatch");
                jb.addActionListener(this);
                jfrm.add(jb);
                
                jlab = new JLabel("Choose a TimePiece");
                jfrm.add(jlab);
                // Display Frame
                jfrm.setVisible(true);
		}

    // Handle Button Click
    public void actionPerformed(ActionEvent ae) {
        jlab.setText("You selected: " + ae.getActionCommand());
    }

    // Main Method
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new JButtonDemo();
            }
        });
    }
}