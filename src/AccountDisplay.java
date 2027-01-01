import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.*;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class AccountDisplay extends JPanel implements Updatable{
private JLabel label;
private JPanel accountsHolder;
private JButton accBtns[];
private AccountSelectionListener accListeners[];
private JButton addBtn, deleteBtn;
private int width, height, currentAcc;
		
	public AccountDisplay() {
		super();
		Updater.AddUpdatable(this);
		
		setBackground(new Color(215,215,215));
		
		label = new JLabel("Racuni", SwingConstants.CENTER);
		Font labelFont = label.getFont();
		label.setFont(new Font(labelFont.getName(), Font.PLAIN, 55));
		
		accountsHolder = new JPanel();
		addBtn 	  =	 new JButton("Dodaj");
		deleteBtn =  new JButton("Obrisi");
		
		accountsHolder.setBackground(getBackground());
		
		addBtn.addActionListener(e -> DataManager.CreateAccount(JOptionPane.showInputDialog("Unesite naziv novog naloga")));
		deleteBtn.addActionListener(e -> DataManager.DeleteAccount());
		
		add(label);
		add(accountsHolder);
		add(addBtn);
		add(deleteBtn);
	}
	
	@Override
	public void Update() {
		String[] accNames = DataManager.GetAccountNames();
		
		if(accBtns != null) {
			for(int i = 0; i < accBtns.length; i++) {
				accountsHolder.remove(accBtns[i]);
				accBtns[i].removeActionListener(accListeners[i]);
			}
		}
		
		if(accNames != null && accNames.length > 0) {
			accBtns = new JButton[accNames.length];
			accListeners = new AccountSelectionListener[accNames.length];
			for(int i = 0; i < accBtns.length; i++) {
				accBtns[i] = new JButton(accNames[i]);
				accountsHolder.add(accBtns[i]);
				accBtns[i].setPreferredSize(new Dimension(width, height/9));
				
				accListeners[i] = new AccountSelectionListener(i);
				accBtns[i].addActionListener(accListeners[i]);
			}

			if(accNames.length-1 < currentAcc)
				SetCurrentAccount(accNames.length-1);
			else
				SetCurrentAccount(currentAcc);
		}else 
			SetCurrentAccount(-1);
		
		setVisible(false);
		setVisible(true);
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
	
	private void SetCurrentAccount(int acc) {
		currentAcc = acc;
		if(acc < 0) {
			DataManager.SetCurrentAccount(null);
			return;
		}
		
		for(int i = 0; i < accBtns.length; i++) {
			if(i==acc) {
				accBtns[i].setEnabled(false);
				accBtns[i].setBackground(new Color(235,255,235));
			}else {
				accBtns[i].setEnabled(true);
				accBtns[i].setBackground(Color.WHITE);
			}
		}
		DataManager.SetCurrentAccount(accBtns[acc].getText());
	}
	
	class AccountSelectionListener implements ActionListener{
		private int acc; 
		
		public AccountSelectionListener(int acc) {
			this.acc = acc;
		}
		
		@Override
		public void actionPerformed(ActionEvent e) {
			SetCurrentAccount(acc);
			Updater.Update();
		}
	}
}