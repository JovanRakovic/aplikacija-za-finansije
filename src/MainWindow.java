import java.awt.*;
import javax.swing.*;

public class MainWindow extends JFrame{
	public MainWindow() {
		setTitle("Java Finansije");
		
		GraphicsDevice gd = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();
		int width = gd.getDisplayMode().getWidth();
		int height = gd.getDisplayMode().getHeight();
		setSize(width, height);
		
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setExtendedState(JFrame.MAXIMIZED_BOTH); 
		setUndecorated(false);
		
		JPanel 	columnPanel = new JPanel(new BorderLayout());
		JPanel 	leftCol = new JPanel(); 
				leftCol.setBackground(Color.RED); // Boje su testa radi samo
				leftCol.setPreferredSize(new Dimension(width/4, height));
		JPanel 	centerCol = new JPanel(); 
				centerCol.setBackground(Color.GREEN); 
				centerCol.setPreferredSize(new Dimension(width/2, height));
		JPanel 	rightCol = new JPanel(); 
				rightCol.setBackground(Color.BLUE); 
				rightCol.setPreferredSize(new Dimension(width/4, height));
			
		columnPanel.add(leftCol, 	BorderLayout.WEST);
		columnPanel.add(centerCol, 	BorderLayout.CENTER);
		columnPanel.add(rightCol, 	BorderLayout.EAST);
		add(columnPanel);
		
		setVisible(true);
	}
	
	public static void main(String[] args) {
		MainWindow win = new MainWindow();
	}

}
