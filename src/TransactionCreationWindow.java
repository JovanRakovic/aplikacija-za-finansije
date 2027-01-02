import java.awt.Dimension;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class TransactionCreationWindow extends JDialog{
private JTextField amount, toYear, toMonth, toDay;
private JComboBox<String> currency, repetition, category;
private TransactionInfo t;

	public TransactionCreationWindow(TransactionInfo ti) {
		super();
		final int WIDTH = 700, HEIGHT = 250, HGAP = 5, VGAP = 5;
		
		t = ti;
		
		setTitle("Go go gadget transaction creator");
		
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setSize(WIDTH, HEIGHT);
		setResizable(false);
		
		FlowLayout layout = new FlowLayout();
		layout.setHgap(HGAP);
		layout.setVgap(VGAP);
		setLayout(layout);
		
		amount 	= new JTextField();
		toYear 	= new JTextField();
		toMonth = new JTextField();
		toDay 	= new JTextField();
		
		currency 	= new JComboBox<String>();
		repetition 	= new JComboBox<String>();
		category 	= new JComboBox<String>();

		Currency c[] = Currency.values();
		for(Currency i : c)
			currency.addItem(i.GetCode());
		
		Repetition r[] = Repetition.values();
		for(Repetition i : r)
			repetition.addItem(i.GetText());
		
		String[] cats = DataManager.GetCategories();
		if(cats != null)
			for(String s : cats)
				category.addItem(s);
		category.addItem("Nekategorisano");
		
		if(t != null){
			amount.	setText(Double. toString(t.amount ));
			toYear.	setText(Integer.toString(t.toYear ));
			toMonth.setText(Integer.toString(t.toMonth));
			toDay.	setText(Integer.toString(t.toDay  ));
			currency.	setSelectedItem(t.currency.GetCode());
			category.	setSelectedItem(t.category);
			repetition.	setSelectedItem(t.repetition.GetText());
		}else
			currency.setSelectedItem(DataManager.GetMainCurrency().GetCode());
		
		JLabel amountLabel 		= new JLabel("Iznos:");
		JLabel currencyLabel 	= new JLabel("Valuta:");
		JLabel categoryLabel 	= new JLabel("Categorija:");
		JLabel repetitionLabel 	= new JLabel("Ponavljanje:");
		JLabel untilLabel 		= new JLabel("Do datuma:");
		JLabel toYearLabel 		= new JLabel("Godina:");
		JLabel toMonthLabel 	= new JLabel("Mjesec:");
		JLabel toDayLabel 		= new JLabel("Dan:");
		
		JButton createBtn = new JButton("Dodaj");
		JButton cancelBtn = new JButton("Odustani");
		
		final int heightPerElement = (int)(HEIGHT/6.5f);
		
		Dimension inputDimension 			= new Dimension(WIDTH/3 - 2 *HGAP, heightPerElement);
		Dimension labelDimension 			= new Dimension(WIDTH/6 - 2 *HGAP, heightPerElement);
		Dimension untilLabelDimension 		= new Dimension(WIDTH/5 - 10*HGAP, heightPerElement);
		Dimension toDateLabelDimension 		= new Dimension(WIDTH/5 - 10*HGAP, heightPerElement);
		Dimension toDateInputDimension 		= new Dimension(WIDTH/5 - 10*HGAP, heightPerElement);
		Dimension btnDimension				= new Dimension(WIDTH/4			 , heightPerElement*2);
		
		amount.			setPreferredSize(inputDimension);
		currency.		setPreferredSize(inputDimension);
		category.		setPreferredSize(inputDimension);
		repetition.		setPreferredSize(inputDimension);
		amountLabel.	setPreferredSize(labelDimension);
		currencyLabel.	setPreferredSize(labelDimension);
		categoryLabel.	setPreferredSize(labelDimension);
		repetitionLabel.setPreferredSize(labelDimension);

		toYear.			setPreferredSize(toDateInputDimension);
		toMonth.		setPreferredSize(toDateInputDimension);
		toDay.			setPreferredSize(toDateInputDimension);
		toYearLabel.	setPreferredSize(toDateLabelDimension);
		toMonthLabel.	setPreferredSize(toDateLabelDimension);
		toDayLabel.		setPreferredSize(toDateLabelDimension);
		untilLabel.		setPreferredSize(untilLabelDimension);

		createBtn.		setPreferredSize(btnDimension);
		cancelBtn.		setPreferredSize(btnDimension);
		
		repetition.addActionListener(e -> {CheckRepetition();});
		createBtn. addActionListener(e -> {AddTransaction();});
		cancelBtn. addActionListener(e -> {dispose();});
		
		add(amountLabel		);
		add(amount			);
		add(currencyLabel	);
		add(currency		);
		add(categoryLabel	);
		add(category		);
		add(repetitionLabel	);
		add(repetition		);
		add(untilLabel		);
		add(toYearLabel		);
		add(toYear			);
		add(toMonthLabel	);
		add(toMonth			);
		add(toDayLabel		);
		add(toDay			);
		add(createBtn		);
		add(cancelBtn		);
		
		CheckRepetition();
		
		setVisible(true);
	}
	
	private void CheckRepetition() {
		boolean set = repetition.getSelectedIndex() != 0;
		toYear.	setEditable(set);
		toMonth.setEditable(set);
		toDay.	setEditable(set);
	}
	
	private void AddTransaction() {
		try {
			int year 	= CalendarManager.GetYear();
			int month 	= CalendarManager.GetMonth();
			int day 	= CalendarManager.GetDay();
			
			double a = Double.parseDouble(amount.getText());
			
			Currency curValues[] = Currency.values();
			Currency c = Currency.EURO;
			String selectedCurrency = (String) currency.getSelectedItem();
			for(Currency c1 : curValues)
				if(c1.GetCode().equals(selectedCurrency)) {
					c = c1;
					break;
				}
			
			Repetition repValues[] = Repetition.values();
			Repetition r = Repetition.ONCE;
			String selectedRepetition = (String) repetition.getSelectedItem();
			for(Repetition r1 : repValues)
				if(r1.GetText().equals(selectedRepetition)) {
					r = r1;
					break;
				}
			
			String cat = (String) category.getSelectedItem();
			
			int toY = 0, toM = 0, toD = 0;
			if(!r.equals(repValues[0])) {
				toY = Integer.parseInt(toYear. getText());
				toM = Integer.parseInt(toMonth.getText()) - 1; // mjeseci idu od 0 do 11...
				toD = Integer.parseInt(toDay.  getText());
				
				toY = (toY < 1900)? 1900 : (toY > 3000)? 3000 : toY;
				toM = (toM < 1	 )? 1 	 : (toM > 11  )? 11   : toM;
				toD = (toD < 1   )? 1    : (toD > 31  )? 31   : toD;
			}
			if(t != null) {
				t.amount = a;
				t.currency = c;
				t.repetition = r;
				t.toYear = toY;
				t.toMonth = toM;
				t.toDay = toD;
				t.category = cat;
				Updater.Update();
				dispose();
			}
			else if(DataManager.AddTransaction(year, month, day, a, c, r, toY, toM, toD, cat)) {
				Updater.Update();
				dispose();
			}
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
			JOptionPane.showMessageDialog(null, "Los unos!", "Kreiranje tranzakcije", JOptionPane.ERROR_MESSAGE);
		}
		
	}
}
