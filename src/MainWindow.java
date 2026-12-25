import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.*;

enum Repetition{
	ONCE("Jendom"),
	DAILY("Dnevno"),
	WEEKLY("Nedeljno"),
	MONTHLY("Mjesecno"),
	YEARLY("Godisnje");
	
	private String action;

    public String getAction()
    {
        return this.action;
    }

    private Repetition(String action)
    {
        this.action = action;
    }
}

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
		
		CategoryDisplay catDisp = new CategoryDisplay();
						catDisp.SetDimensions(width/2 - 2*STD_PAD, (height - 2*STD_PAD)/4);
		CalendarDisplay calDisp 	= new CalendarDisplay();
						calDisp.	SetDimensions(width/2 - 2*STD_PAD, (height - 2*STD_PAD) - (int)((height - 2*STD_PAD)/3.10f));
						calDisp.	UpdateDisplay();
						
		centerCol.add(catDisp);
		centerCol.add(calDisp);
						
		TransactionsColumn transCol = new TransactionsColumn();
						   transCol.SetDimensions(width/4 - 2*STD_PAD, height - 2*STD_PAD);
		
		rightCol.add(transCol);
						   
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

class CategoryDisplay extends JPanel{
ArrayList<CategoryColumn> cats;
private static final int BORDER_THICKNESS = 3;
	public CategoryDisplay() {
		super();
		setBorder(BorderFactory.createLineBorder(Color.black, BORDER_THICKNESS));
		
		FlowLayout layout = (FlowLayout)getLayout();
		layout.setVgap(0);
		
		cats = new ArrayList<CategoryColumn>();
		
		// test vrijednosti
		cats.add(new CategoryColumn("Hrana"));
		cats.add(new CategoryColumn("Struja"));
		cats.add(new CategoryColumn("Kirija"));
		cats.add(new CategoryColumn("Addiction"));
		cats.add(new CategoryColumn("Pet Rock"));
		
		for(CategoryColumn c : cats)
			add(c);
	}
	
	public void SetDimensions(int width, int height) {
		setPreferredSize(new Dimension(width, height));
		for(CategoryColumn c : cats)
			c.SetDimensions(width/(cats.size()+1), height-2*BORDER_THICKNESS); // Nisam siguran zasto ne ispada dobro ako se ne doda 1 na br elemenata, vjerovatno nesto specificno za ArrayList
	}
}

class CategoryColumn extends JPanel{
private JLabel catName, spentAmount;
private JPanel emptySpace, filledSpace;
private int width, height;

	public CategoryColumn(String cName) {
		super();
		FlowLayout layout = (FlowLayout)getLayout();
		layout.setVgap(0);
		
		catName 	= 	new JLabel(cName, SwingConstants.CENTER);
		spentAmount = 	new JLabel("0€" , SwingConstants.CENTER);
		emptySpace 	= 	new JPanel();
		emptySpace.		setBackground(new Color(0,0,0,0));
		filledSpace = 	new JPanel();
		filledSpace.	setBackground(Color.RED);
		
		add(catName);
		add(emptySpace);
		add(filledSpace);
		add(spentAmount);
	}

	private void UpdateColumn(float relativeAmount) {
		emptySpace.	setPreferredSize(new Dimension(width/2, (int)((height - height/3) * (1-relativeAmount))));
		filledSpace.setPreferredSize(new Dimension(width/2, (int)((height - height/3) * relativeAmount)));
	}
	
	public void SetDimensions(int width, int height) {
		this.width 	= width;
		this.height = height;
					setPreferredSize(new Dimension(width, height));
		catName.	setPreferredSize(new Dimension(width, height/7));
		spentAmount.setPreferredSize(new Dimension(width, height/7));
		UpdateColumn(0.5f);
	}
	
	public void UpdateCategory(double spentA, float relativeAmount) {
		spentAmount.setText(spentA + "€");
		UpdateColumn(relativeAmount);
	}
}

class CalendarDisplay extends JPanel{
private JPanel calendarGrid, dayLabelsHolder;
private JButton leftBtn, rightBtn;
private JLabel dateLabel;
private JLabel[] dayLabels;
private JButton[][] btnGrid;
private static final int CALENDAR_ROWS = 6, CALENDAR_COLS = 7, VGAP = 5;
	public CalendarDisplay() {
		super();
		FlowLayout layout = (FlowLayout)getLayout();
		layout.setHgap(0);
		layout.setVgap(VGAP);
		
		calendarGrid = 	new JPanel	(new GridLayout(CALENDAR_ROWS,CALENDAR_COLS));
		leftBtn 	 =	new JButton	("Prethodni");
		rightBtn 	 = 	new JButton	("Naredni");
		dateLabel	 = 	new JLabel	("Mart 2026", SwingConstants.CENTER);
		dayLabels	 = 	new JLabel[] {new JLabel("Ponedeljak"), new JLabel("Utorak"), new JLabel("Srijeda"),
									  new JLabel("Cetvrtak"), new JLabel("Petak"), new JLabel("Subota"),
									  new JLabel("Nedelja")};
		dayLabelsHolder = new JPanel();
		
		btnGrid = new JButton[CALENDAR_ROWS][CALENDAR_COLS];
		
		for(int i = 0; i < CALENDAR_ROWS; i++)
			for(int j = 0; j < CALENDAR_COLS; j++) {
				btnGrid[i][j] = new JButton();
				calendarGrid.add(btnGrid[i][j]);
			}
		
		add(leftBtn);
		add(dateLabel);
		add(rightBtn);
		
		for(JLabel l : dayLabels) {
			l.setHorizontalAlignment(SwingConstants.CENTER);
			dayLabelsHolder.add(l);
		}
		
		add(dayLabelsHolder);
		
		add(calendarGrid);
	}
	
	public void SetDimensions(int width, int height) {
						setPreferredSize(new Dimension(width,height));
		leftBtn.		setPreferredSize(new Dimension(width/10, height/15));
		rightBtn.		setPreferredSize(new Dimension(width/10, height/15));
		dateLabel.		setPreferredSize(new Dimension(width/6,  height/15));
		
		for(JLabel l : dayLabels)
			l.			setPreferredSize(new Dimension((int)(width*.965f)/dayLabels.length, height/15));
		
		calendarGrid.	setPreferredSize(new Dimension(width, height - height/15*2 - VGAP*4));
	}
	
	public void UpdateDisplay() {
		byte start = 4, length = 30;
		for(int i = 0; i < CALENDAR_ROWS; i++)
			for(int j = 0; j < CALENDAR_COLS; j++) {
				if(i*CALENDAR_COLS+j < start-1 || i*CALENDAR_COLS+j > start+length-2) {
					btnGrid[i][j].setEnabled(false);
					btnGrid[i][j].setText("");
				}
				else {
					btnGrid[i][j].setEnabled(true);
					btnGrid[i][j].setText(Integer.toString(i*CALENDAR_COLS+j-start+2));
				}
			}
	}
}

class TransactionsColumn extends JPanel{
private JLabel label;
private JScrollPane sPane;
private TransactionsDisplay transDisp;
private JButton btn;
	
	public TransactionsColumn() {
		super();
		
		label = new JLabel("IDK", SwingConstants.CENTER);
		Font labelFont = label.getFont();
		label.setFont(new Font(labelFont.getName(), Font.PLAIN, 50));
		
		transDisp = new TransactionsDisplay();
		sPane = new JScrollPane(transDisp);
		
		btn = new JButton("Dodaj");
		
		add(label);
		add(sPane);
		add(btn);
	}
	
	public void SetDimensions(int width, int height) {
					setPreferredSize(new Dimension(width, height));
		label.		setPreferredSize(new Dimension(width, height/10 - 5));
		btn.		setPreferredSize(new Dimension(width, height/10 - 10));
		sPane.		setPreferredSize(new Dimension(width, height - height/4 - 15));
		transDisp.	SetDimensions	(width, height - height/4 - 15);
	}
}

class TransactionsDisplay extends JPanel{
private TransacionCard cards[];
	public TransactionsDisplay() {
		super();
		cards = new TransacionCard[] {new TransacionCard(100.0, (byte)1, Repetition.ONCE), 
									  new TransacionCard(-100.0, (byte)1, Repetition.ONCE), 
									  new TransacionCard(-100.0, (byte)1, Repetition.ONCE), 
									  new TransacionCard(-100.0, (byte)1, Repetition.ONCE), 
									  new TransacionCard(-100.0, (byte)1, Repetition.ONCE), 
									  new TransacionCard(-100.0, (byte)1, Repetition.ONCE), 
									  new TransacionCard(-100.0, (byte)1, Repetition.ONCE)};
		
		for(TransacionCard c : cards)
			add(c);
	}
	
	public void SetDimensions(int width, int height) {
		setPreferredSize(new Dimension(width, (height/5+5) * cards.length));
		for(TransacionCard c : cards)
			c.SetDimensions(width-10, height/5);
	}
}

class TransacionCard extends JPanel{
private JLabel amountLabel, categoryLabel, repeatLabel;
private JButton editBtn, deleteBtn;
private static final byte HGAP = 5;
	public TransacionCard(double amount, byte category, Repetition repeat) {
		super();

		setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
		
		FlowLayout layout = (FlowLayout)getLayout();
		layout.setVgap(0);
		layout.setHgap(HGAP);
		
		amountLabel 	= new JLabel(Double.toString(amount));
		categoryLabel 	= new JLabel("Test cat");
		repeatLabel		= new JLabel(repeat.getAction());
		editBtn 		= new JButton("Promijeni");
		deleteBtn		= new JButton("Ukloni");
		deleteBtn.setBackground(new Color(255,150,150));
		

		Font labelFont = amountLabel.getFont();
		amountLabel.	setFont(new Font(labelFont.getName(), Font.PLAIN, 20));
		categoryLabel.	setFont(new Font(labelFont.getName(), Font.PLAIN, 15));
		repeatLabel.	setFont(new Font(labelFont.getName(), Font.PLAIN, 15));
		
		if(amount < 0.0)
			setBackground(new Color(255,200,200));
		else
			setBackground(new Color(200,255,200));
		
		add(amountLabel);
		add(categoryLabel);
		add(repeatLabel);
		add(editBtn);
		add(deleteBtn);
	}
	
	public void SetDimensions(int width, int height) {
						setPreferredSize(new Dimension(width, height));
		width = (int)(width * .95f);
		amountLabel.	setPreferredSize(new Dimension(width/2 - HGAP, height/3 - 3));
		categoryLabel.	setPreferredSize(new Dimension(width/2 - HGAP, height/3 - 3));
		repeatLabel.	setPreferredSize(new Dimension(width, height/3 - 3));
		editBtn.		setPreferredSize(new Dimension(width/2 - HGAP, height/3 - 3));;
		deleteBtn.		setPreferredSize(new Dimension(width/2 - HGAP, height/3 - 3));
	}
}