import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class CategoryDisplay extends JPanel implements Updatable{
private CategoryColumn[] cats;
private int width, height;
private static final int BORDER_THICKNESS = 3;
	public CategoryDisplay() {
		super();
		Updater.AddUpdatable(this);
		
		setBackground(new Color(215,215,215));
		setBorder(BorderFactory.createLineBorder(Color.black, BORDER_THICKNESS));
		
		FlowLayout layout = (FlowLayout)getLayout();
		layout.setVgap(0);
	}
	
	public void SetDimensions(int width, int height) {
		this.width = width;
		this.height = height;
		setPreferredSize(new Dimension(width, height));
	}

	private void AddCategory(String name, int i) {
		cats[i] = new CategoryColumn(name);
		cats[i].SetDimensions(width/(cats.length+1), height-2*BORDER_THICKNESS);
		cats[i].setBackground(getBackground());
		add(cats[i]);
	}
	
	@Override
	public void Update() {
		String[] categories = DataManager.GetCategories();
		boolean ind = (cats == null);
		if(!ind)
			for(int i = 0; i < categories.length; i++)
				if(!categories[i].equals(cats[i].GetName())) {
					ind = true;
					break;
				}
		
		if(ind) {
			if(cats != null)
				for(int i = 0; i < cats.length; i++)
					remove(cats[i]);
			
			if(categories != null) {
				cats = new CategoryColumn[categories.length + 1];
				for(int i = 0; i < categories.length; i++) {
					AddCategory(categories[i], i);
				}
			}
			AddCategory("Nekategorisano", cats.length-1);
		}
		
		double amountPerCat[] = new double[cats.length];
		TransactionInfo[] info = DataManager.GetTransactionsForSelectedMonth();
		if(info == null || info.length == 0)
			for(int i = 0; i < amountPerCat.length; i++)
				amountPerCat[i] = 0.0;
		else
			for(TransactionInfo inf : info) {
				ind = true;
				for(int i = 0; i < cats.length-1; i++)
					if(cats[i].GetName().equals(inf.category)) {
						amountPerCat[i] += inf.amount / inf.currency.GetConversion();
						ind = false;
						break;
					}
				if(ind)
					amountPerCat[cats.length-1] += inf.amount / inf.currency.GetConversion();
			}
		
		double sum = 0.0;
		for(int i = 0; i < amountPerCat.length; i++) {
			sum += Math.abs(amountPerCat[i]);
			amountPerCat[i] *= DataManager.GetMainCurrency().GetConversion();
		}
		sum = sum * DataManager.GetMainCurrency().GetConversion();
		
		if(sum != 0.0)
			for(int i = 0; i < cats.length; i++)
				cats[i].UpdateCategory(amountPerCat[i], (float)(Math.abs(amountPerCat[i])/sum));
		else
			for(int i = 0; i < cats.length; i++)
				cats[i].UpdateCategory(0.0, 0.0f);
		
		setVisible(false);
		setVisible(true);
	}
}

class CategoryColumn extends JPanel{
private JLabel catName, spentAmount;
private JPanel emptySpace, filledSpace;
private int width, height;
private String name;

	public CategoryColumn(String cName) {
		super();
		FlowLayout layout = (FlowLayout)getLayout();
		layout.setVgap(0);
		
		name = cName;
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

	private void UpdateBar(float relativeAmount) {
		emptySpace.	setPreferredSize(new Dimension(width/2, (int)((height - height/3) * (1-relativeAmount))));
		filledSpace.setPreferredSize(new Dimension(width/2, (int)((height - height/3) * relativeAmount)));
	}
	
	public void SetDimensions(int width, int height) {
		this.width 	= width;
		this.height = height;
					setPreferredSize(new Dimension(width, height));
		catName.	setPreferredSize(new Dimension(width, height/7));
		spentAmount.setPreferredSize(new Dimension(width, height/7));
		UpdateBar(0.0f);
	}
	
	public void UpdateCategory(double spentA, float relativeAmount) {
		spentA *= 100;
		Math.round(spentA);
		spentA /= 100;
		
		spentAmount.setText(spentA + " " + DataManager.GetMainCurrency().GetCode());
		UpdateBar(relativeAmount);
		
		filledSpace.setBackground((spentA < 0.0)? Color.RED : Color.GREEN);
		
		setVisible(false);
		setVisible(true);
	}
	
	public String GetName() {
		return name;
	}
}
