public enum Repetition{
	ONCE	("Jendom"),
	DAILY	("Dnevno"),
	WEEKLY	("Nedeljno"),
	MONTHLY	("Mjesecno"),
	YEARLY	("Godisnje");
	
	private String text;

    public String GetText()
    {
        return this.text;
    }

    private Repetition(String text)
    {
        this.text = text;
    }
}
