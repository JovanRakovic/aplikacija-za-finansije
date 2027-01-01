import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class CalendarDisplay extends JPanel implements Updatable{
private JPanel calendarGrid, dayLabelsHolder;
private JButton leftBtn, rightBtn, dateBtn;
private JLabel[] dayLabels;
private JButton[][] btnGrid;
private CalendarBtnListner[][] btnListeners;
private static final int CALENDAR_ROWS = 6, CALENDAR_COLS = 7, VGAP = 5;
private static final String months[] = new String[] {"JAN", "FEB", "MAR", "APR", "MAJ", "JUN", "JUL", "AVG", "SEP", "OKT", "NOV", "DEC"};
	public CalendarDisplay() {
		super();
		Updater.AddUpdatable(this);
		
		FlowLayout layout = (FlowLayout)getLayout();
		layout.setHgap(0);
		layout.setVgap(VGAP);

		setBackground(new Color(215,215,215));
		
		calendarGrid = 	new JPanel	(new GridLayout(CALENDAR_ROWS,CALENDAR_COLS));
		leftBtn 	 =	new JButton	("Prethodni");
		rightBtn 	 = 	new JButton	("Naredni");
		dateBtn	 	 = 	new JButton	("DEC 2026");
		dayLabels	 = 	new JLabel[] {new JLabel("Nedelja"),new JLabel("Ponedeljak"), new JLabel("Utorak"), new JLabel("Srijeda"),
									  new JLabel("Cetvrtak"), new JLabel("Petak"), new JLabel("Subota")};
		dayLabelsHolder = new JPanel();
		dayLabelsHolder.setBackground(getBackground());
		
		btnGrid = new JButton[CALENDAR_ROWS][CALENDAR_COLS];
		btnListeners = new CalendarBtnListner[CALENDAR_ROWS][CALENDAR_COLS];
		
		for(int i = 0; i < CALENDAR_ROWS; i++)
			for(int j = 0; j < CALENDAR_COLS; j++) {
				btnGrid[i][j] = new JButton();
				calendarGrid.add(btnGrid[i][j]);
				btnListeners[i][j] = new CalendarBtnListner();
				btnGrid[i][j].addActionListener(btnListeners[i][j]);
			}
		
		leftBtn.	addActionListener(e -> BtnMonthOffset(-1));
		rightBtn.	addActionListener(e -> BtnMonthOffset( 1));
		dateBtn.  	addActionListener(e -> {
			String temp = JOptionPane.showInputDialog("Unesite datum u formatu JAN 2027");
			if(temp == null)
				return;
			
			temp = temp.toUpperCase();
			String temp2[] = temp.trim().split(" ");
			int month = -1;
			for(int i = 0; i < months.length; i++)
				if(months[i].equals(temp2[0])) {
					month = i;
					break;
				}
			
			if(month < 0) {
				JOptionPane.showMessageDialog(null, "Los unos", "Los unos", JOptionPane.ERROR_MESSAGE);
				return;
			}
			
			int year = 0;
			try {
				year = Integer.parseInt(temp2[1]);
				
			}catch(NumberFormatException e1) {
				JOptionPane.showMessageDialog(null, "Los unos", "Los unos", JOptionPane.ERROR_MESSAGE);
				return;
			}
			
			if(year < 1900) // nasumicne granice. Imacemo velike probleme kao drustvo ako se java jos bude koristila u godini 3000
				year = 1900;
			else if(year > 3000)
				year = 3000;
			
			CalendarManager.SetYearAndMonth(year, month);
			Updater.Update();
		});
		
		add(leftBtn);
		add(dateBtn);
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
		dateBtn.		setPreferredSize(new Dimension(width/6,  height/15));
		
		for(JLabel l : dayLabels)
			l.			setPreferredSize(new Dimension((int)(width*.965f)/dayLabels.length, height/15));
		
		calendarGrid.	setPreferredSize(new Dimension(width, height - height/15*2 - VGAP*4));
	}
	
	@Override
	public void Update() {
		int firstDayOfMonth = CalendarManager.GetFirstDayOfMonth();
		int lengthOfMonth   = CalendarManager.GetMonthLength();
		int day				= CalendarManager.GetDay();
		for(int i = 0; i < CALENDAR_ROWS; i++)
			for(int j = 0; j < CALENDAR_COLS; j++) {
				if(i*CALENDAR_COLS+j < firstDayOfMonth-1 || i*CALENDAR_COLS+j > firstDayOfMonth+lengthOfMonth-2) {
					btnGrid[i][j].setEnabled(false);
					btnGrid[i][j].setText("");
					btnGrid[i][j].setBackground(Color.LIGHT_GRAY);
				}
				else {
					int num = i*CALENDAR_COLS+j-firstDayOfMonth+2;
					btnGrid[i][j].setEnabled(true);
					btnGrid[i][j].setText(Integer.toString(num));
					btnGrid[i][j].setBackground((num == day)? new Color(220, 220, 255) : Color.WHITE);
					btnListeners[i][j].SetDay(num);
				}
			}
		
		dateBtn.setText(months[CalendarManager.GetMonth()] + " " + Integer.toString(CalendarManager.GetYear()));
	}
	
	public void BtnMonthOffset(int offset) {
		CalendarManager.MonthOffset(offset);
		Updater.Update();
	}
	
	private class CalendarBtnListner implements ActionListener{
		
		int day;
		
		public CalendarBtnListner() {
			day = 0;
		}
		
		public void SetDay(int day){
			this.day = day;
		}
		
		@Override
		public void actionPerformed(ActionEvent e) {
			CalendarManager.SetDayOfMonth(day);
			Updater.Update();
		}
		
	}
}
