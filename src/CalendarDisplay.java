import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class CalendarDisplay extends JPanel{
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