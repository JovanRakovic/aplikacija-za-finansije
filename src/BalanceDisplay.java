import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class BalanceDisplay extends JPanel implements Updatable{
private JLabel mainCurrencyLabel;
private JButton secondaryCurrency[];
private CurrencyChangeListener currencyListeners[];
private Currency mainCurrency;
private double currentBalance;
	
	private class CurrencyChangeListener implements ActionListener{
		private Currency currency;
		
		public CurrencyChangeListener(Currency c) {
			currency = c;
		}
		
		public void SetCurrency(Currency c) {
			currency = c;
		}
		
		@Override
		public void actionPerformed(ActionEvent e) {
			ChangeMainCurrency(currency);
		}
	}

	public BalanceDisplay() {
		super();
		Updater.AddUpdatable(this);
		
		mainCurrency = Currency.EURO;
		
		setBackground(new Color(215,215,215));
		
		mainCurrencyLabel = new JLabel("1 EUR", SwingConstants.CENTER);
		Font labelFont = mainCurrencyLabel.getFont();
		mainCurrencyLabel.setFont(new Font(labelFont.getName(), Font.PLAIN, 55));
		
		secondaryCurrency = new JButton[Currency.values().length - 1];
		currencyListeners = new CurrencyChangeListener[secondaryCurrency.length];

		Currency c[] = Currency.values();
		for(int i = 0; i < secondaryCurrency.length; i++) {
			secondaryCurrency[i] = new JButton();
			currencyListeners[i] = new CurrencyChangeListener(c[i+1]);
			secondaryCurrency[i].addActionListener(currencyListeners[i]);
		}
		
		add(mainCurrencyLabel);
		for(int i = 0; i < secondaryCurrency.length; i++)
			add(secondaryCurrency[i]);
	}
	
	public void SetDimensions(int width, int height) {
		setPreferredSize(new Dimension(width, height));
		mainCurrencyLabel.setPreferredSize(new Dimension(width, height/3));
		for(int i = 0; i < secondaryCurrency.length; i++) {
			secondaryCurrency[i].setPreferredSize(new Dimension(width, (int)(height/1.7f/secondaryCurrency.length)));
		}
	}

	@Override
	public void Update() {
		currentBalance = DataManager.GetCurrentBalance();
		double converted = (mainCurrency == Currency.EURO)? currentBalance : currentBalance * mainCurrency.GetConversion();
		
		mainCurrencyLabel.setText(Double.toString(converted) + " " + mainCurrency.GetCode());
		
		Currency c[] = Currency.values();
		for(int i = 0, j = 0; i < c.length; i++) {
			if(c[i] == mainCurrency)
				continue;
			secondaryCurrency[j].setText(Double.toString(currentBalance*c[i].GetConversion()) + " " + c[i].GetCode());
			j++;
		}
	}

	public void ChangeMainCurrency(Currency c) {
		mainCurrency = c;
		
		Currency c_[] = Currency.values();
		for(int i = 0, j = 0; i < c_.length; i++) {
			if(c_[i] == mainCurrency)
				continue;
			currencyListeners[j].SetCurrency(c_[i]);
			j++;
		}
		
		Updater.Update();
	}
}