import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;


public class MainWindow extends JFrame{
private static final int STD_PAD = 10;
	
	public MainWindow() {
		super();
		setTitle("Java Finansije");
		
		/*GraphicsDevice gd = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();
		int width = gd.getDisplayMode().getWidth();
		int height = gd.getDisplayMode().getHeight();
		setSize(width, height);*/
		
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setExtendedState(JFrame.MAXIMIZED_BOTH); 
		setUndecorated(false);

		setVisible(true);
		
		int width  = getWidth();
		int height = getHeight();
		
		Updater.Setup();
		DataManager.Setup();
		
		EmptyBorder stdBorder = new EmptyBorder(STD_PAD, STD_PAD, STD_PAD, STD_PAD);
		
		JPanel 	columnPanel = new JPanel(new BorderLayout());
		JPanel 	leftCol = new JPanel(); 
				//leftCol.setBackground(Color.RED); // Boje su testa radi samo
				leftCol.setPreferredSize(new Dimension(width/4, height));
				leftCol.setBorder(stdBorder);
		JPanel 	centerCol = new JPanel(); 
				//centerCol.setBackground(Color.GREEN); 
				centerCol.setPreferredSize(new Dimension(width/2, height));
				centerCol.setBorder(stdBorder);
		JPanel 	rightCol = new JPanel(); 
				//rightCol.setBackground(Color.BLUE); 
				rightCol.setPreferredSize(new Dimension(width/4, height));
				rightCol.setBorder(stdBorder);
		
		BalanceDisplay balanceDisplay = new BalanceDisplay();
		balanceDisplay.SetDimensions(width/4 - 2*STD_PAD, (height - 2*STD_PAD)/3);
		
		AccountDisplay accDisp = new AccountDisplay();
		accDisp.SetDimensions(width/4 - 2*STD_PAD, (int)((height - 2*STD_PAD)/1.69f));
		
		leftCol.add(balanceDisplay);
		leftCol.add(accDisp);

		CalendarManager.Setup();
		
		CategoryDisplay catDisp = new CategoryDisplay();
						catDisp.SetDimensions(width/2 - 2*STD_PAD, (height - 2*STD_PAD)/4);
		CalendarDisplay calDisp 	= new CalendarDisplay();
						calDisp.	SetDimensions(width/2 - 2*STD_PAD, (height - 2*STD_PAD) - (int)((height - 2*STD_PAD)/3.10f));
						calDisp.	Update();
						
		centerCol.add(catDisp);
		centerCol.add(calDisp);
						
		TransactionsSection transCol = new TransactionsSection();
						    transCol.SetDimensions(width/4 - 2*STD_PAD, height - 2*STD_PAD);
		
		rightCol.add(transCol);
						   
		columnPanel.add(leftCol, 	BorderLayout.WEST);
		columnPanel.add(centerCol, 	BorderLayout.CENTER);
		columnPanel.add(rightCol, 	BorderLayout.EAST);
		add(columnPanel);
		
		Updater.Update();
		
	}
	
	public static void main(String[] args) {
		MainWindow win = new MainWindow();
	}

}