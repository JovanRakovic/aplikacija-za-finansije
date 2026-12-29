import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class CategoryDisplay extends JPanel{
ArrayList<CategoryColumn> cats;
private static final int BORDER_THICKNESS = 3;
	public CategoryDisplay() {
		super();

		setBackground(new Color(215,215,215));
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
		
		for(CategoryColumn c : cats) {
			c.setBackground(getBackground());
			add(c);
		}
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
