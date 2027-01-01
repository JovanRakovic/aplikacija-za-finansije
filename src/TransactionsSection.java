import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;

public class TransactionsSection extends JPanel implements Updatable{
private JLabel label;
private JScrollPane sPane;
private TransactionsDisplay transDisp;
private JButton addBtn;
private int width, height;
	
	public TransactionsSection() {
		super();
		Updater.AddUpdatable(this);
		
		setBackground(new Color(215,215,215));
		
		label = new JLabel("IDK", SwingConstants.CENTER);
		Font labelFont = label.getFont();
		label.setFont(new Font(labelFont.getName(), Font.PLAIN, 50));
		
		transDisp = new TransactionsDisplay();
		sPane = new JScrollPane(transDisp);
		
		addBtn = new JButton("Dodaj");
		addBtn.addActionListener(e -> {new TransactionCreationWindow(null);});
		
		add(label);
		add(sPane);
		add(addBtn);
	}
	
	@Override
	public void Update() {
		TransactionInfo ti[] = DataManager.GetTransactionsForSelectedDay();
		
		double sum = 0;
		for(int i = 0; i < ti.length; i++)
			sum += ti[i].amount / ti[i].currency.GetConversion();
		
		sum *= 100; // zaokruzivanje na dvije decimale
		Math.round(sum);
		sum /= 100;
		
		label.setText(Double.toString(sum * DataManager.GetMainCurrency().GetConversion()) + " " + DataManager.GetMainCurrency().GetCode());
		transDisp.Update(ti);
		
		setVisible(false);
		setVisible(true);
	}
	
	public void SetDimensions(int width, int height) {
		this.width 	= width;
		this.height = height;
					setPreferredSize(new Dimension(width, height));
		label.		setPreferredSize(new Dimension(width, height/10 - 5));
		addBtn.		setPreferredSize(new Dimension(width, height/10 - 10));
		sPane.		setPreferredSize(new Dimension(width, height - height/4 - 15));
		transDisp.	SetDimensions	(width, height - height/4 - 15);
	}
}

class TransactionsDisplay extends JPanel{
private TransacionCard cards[];
private int width, height;
	public TransactionsDisplay() {
		super();
		cards = new TransacionCard[0];
	}
	
	public void Update(TransactionInfo ti[]) {
		if(cards != null && cards.length > 0){
			for(TransacionCard c : cards)
				remove(c);
		}
		
		cards = new TransacionCard[ti.length];
		
		for(int i = 0; i < cards.length; i++)
			cards[i] = new TransacionCard(ti[i]);
		
		for(TransacionCard c : cards)
			add(c);
		
		RecalculateDimensions();
		
		setVisible(false);
		setVisible(true);
	}
	
	private void RecalculateDimensions() {
		setPreferredSize(new Dimension(width, (height/5+5) * cards.length));
		for(TransacionCard c : cards)
			c.SetDimensions(width-10, height/5);
	}
	
	public void SetDimensions(int width, int height) {
		this.width  = width;
		this.height = height;
		setPreferredSize(new Dimension(width, (height/5+5) * cards.length));
	}
}

class TransacionCard extends JPanel{
private JLabel amountLabel, categoryLabel, repeatLabel, currencyLabel;
private JButton editBtn, deleteBtn;
private TransactionInfo t;
private static final byte HGAP = 5;
	public TransacionCard(TransactionInfo ti) {
		super();

		t = ti;
		setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
		
		FlowLayout layout = (FlowLayout)getLayout();
		layout.setVgap(0);
		layout.setHgap(HGAP);
		
		amountLabel 	= new JLabel(Double.toString(ti.amount));
		currencyLabel	= new JLabel(ti.currency.GetCode());
		categoryLabel 	= new JLabel(ti.category);
		repeatLabel		= new JLabel(ti.repetition.GetText());
		editBtn 		= new JButton("Promijeni");
		deleteBtn		= new JButton("Ukloni");
		deleteBtn.setBackground(new Color(255,150,150));
		deleteBtn.addActionListener(e -> {DataManager.RemoveTransaction(ti);});
		editBtn.  addActionListener(e -> {new TransactionCreationWindow(ti);});
		
		Font labelFont = amountLabel.getFont();
		amountLabel.	setFont(new Font(labelFont.getName(), Font.PLAIN, 20));
		currencyLabel.	setFont(new Font(labelFont.getName(), Font.PLAIN, 20));
		categoryLabel.	setFont(new Font(labelFont.getName(), Font.PLAIN, 15));
		repeatLabel.	setFont(new Font(labelFont.getName(), Font.PLAIN, 15));
		
		if(ti.amount < 0.0)
			setBackground(new Color(255,200,200));
		else
			setBackground(new Color(200,255,200));
		
		add(amountLabel);
		add(currencyLabel);
		add(categoryLabel);
		add(repeatLabel);
		add(editBtn);
		add(deleteBtn);
	}
	
	public void SetDimensions(int width, int height) {
						setPreferredSize(new Dimension(width, height));
		width = (int)(width * .95f);
		amountLabel.	setPreferredSize(new Dimension(width/2 - HGAP, height/3 - 3));
		currencyLabel.  setPreferredSize(new Dimension(width/2 - HGAP, height/3 - 3));
		categoryLabel.	setPreferredSize(new Dimension(width/2 - HGAP, height/3 - 3));
		repeatLabel.	setPreferredSize(new Dimension(width/2, height/3 - 3));
		editBtn.		setPreferredSize(new Dimension(width/2 - HGAP, height/3 - 3));;
		deleteBtn.		setPreferredSize(new Dimension(width/2 - HGAP, height/3 - 3));
	}
}