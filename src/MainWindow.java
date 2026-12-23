import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.*;

public class MainWindow extends JFrame{
private static int STD_PAD = 10;
	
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
		
		EmptyBorder stdBorder = new EmptyBorder(STD_PAD, STD_PAD, STD_PAD, STD_PAD);
		
		JPanel 	columnPanel = new JPanel(new BorderLayout());
		JPanel 	leftCol = new JPanel(); 
				leftCol.setBackground(Color.RED); // Boje su testa radi samo
				leftCol.setPreferredSize(new Dimension(width/4, height));
				leftCol.setBorder(stdBorder);
		JPanel 	centerCol = new JPanel(); 
				centerCol.setBackground(Color.GREEN); 
				centerCol.setPreferredSize(new Dimension(width/2, height));
				centerCol.setBorder(stdBorder);
		JPanel 	rightCol = new JPanel(); 
				rightCol.setBackground(Color.BLUE); 
				rightCol.setPreferredSize(new Dimension(width/4, height));
				rightCol.setBorder(stdBorder);
		
		BalanceDisplay balanceDisplay = new BalanceDisplay();
		balanceDisplay.SetDimensions(width/4 - 2*STD_PAD, (height - 2*STD_PAD)/3);
		
		AccountDisplay accDisp = new AccountDisplay();
		accDisp.SetDimensions(width/4 - 2*STD_PAD, (int)((height - 2*STD_PAD)/1.69f));
		
		leftCol.add(balanceDisplay);
		leftCol.add(accDisp);
		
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

class BalanceDisplay extends JPanel{
private JLabel mainCurrency;
private JButton secondaryCurrency[] = new JButton[4];
	
	public BalanceDisplay() {
		super();
		
		mainCurrency = new JLabel("1 EUR", SwingConstants.CENTER);
		Font labelFont = mainCurrency.getFont();
		mainCurrency.setFont(new Font(labelFont.getName(), Font.PLAIN, 75));
		
		for(int i = 0; i < secondaryCurrency.length; i++) {
			secondaryCurrency[i] = new JButton();
		}
		
		secondaryCurrency[0].setText("1000.0     DOR");
		secondaryCurrency[1].setText("1000.0     PND");
		secondaryCurrency[2].setText("1000.0     RSD");
		secondaryCurrency[3].setText("1000.0     UAH");
		
		add(mainCurrency);
		for(int i = 0; i < secondaryCurrency.length; i++)
			add(secondaryCurrency[i]);
	}
	
	public void SetDimensions(int width, int height) {
		setPreferredSize(new Dimension(width, height));
		mainCurrency.setPreferredSize(new Dimension(width, height/3));
		for(int i = 0; i < secondaryCurrency.length; i++) {
			secondaryCurrency[i].setPreferredSize(new Dimension(width, (int)(height/1.7f/secondaryCurrency.length)));
		}
	}
}

class AccountDisplay extends JPanel{
private JLabel label;
private JPanel accountsHolder;
private ArrayList<JButton> accounts;
private JButton addBtn, deleteBtn;
private int width, height;
		
	public AccountDisplay() {
		super();
		label = new JLabel("Racuni", SwingConstants.CENTER);
		Font labelFont = label.getFont();
		label.setFont(new Font(labelFont.getName(), Font.PLAIN, 75));
		
		accountsHolder = new JPanel();
		accounts = new ArrayList<JButton>();
		
		addBtn 	  =	 new JButton("Dodaj");
		deleteBtn =  new JButton("Obrisi");
		
		add(label);
		add(accountsHolder);
		add(addBtn);
		add(deleteBtn);
	}
	
	public void SetDimensions(int width, int height) {
		this.width = width;
		this.height = height;
						setPreferredSize(new Dimension(width, height));
		label.			setPreferredSize(new Dimension(width, height/5));
		accountsHolder.	setPreferredSize(new Dimension(width, (int)(height/1.45f)));
		addBtn.			setPreferredSize(new Dimension(width/3, height/12));
		deleteBtn.		setPreferredSize(new Dimension(width/3, height/12));
	}
}